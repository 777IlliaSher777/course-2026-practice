package ua.com.kisit.course2026practice.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.com.kisit.course2026practice.entity.*;
import ua.com.kisit.course2026practice.repository.PaymentRepository;
import ua.com.kisit.course2026practice.repository.CardRepository;
import ua.com.kisit.course2026practice.repository.TransactionRepository;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Optional;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final CardRepository cardRepository;
    private final TransactionRepository transactionRepository;

    public PaymentService(PaymentRepository paymentRepository,
                          CardRepository cardRepository,
                          TransactionRepository transactionRepository) {
        this.paymentRepository = paymentRepository;
        this.cardRepository = cardRepository;
        this.transactionRepository = transactionRepository;
    }

    /**
     * Виконати переказ.
     *
     * Примітки:
     * - Використовуємо блокування рядка картки через cardRepository.findByIdForUpdate(...) (PESSIMISTIC_WRITE).
     * - Комісія: 1% від суми + 5.00 UAH, округлення до 2 знаків (HALF_UP).
     * - Перевіряємо, що сума > 0, що баланс відправника покриває amount + commission.
     * - Забороняємо переказ на ту ж саму картку.
     * - Якщо receiverCardId не вказано, але вказано receiverCardNumber — намагаємось знайти картку по номеру; якщо не знайдена, зберігаємо номер у Payment (external transfer).
     * - Додаємо поле context (опис операції) і зберігаємо його у Payment та Transaction.
     *
     * Метод працює в транзакції (rollback при RuntimeException).
     */
    @Transactional
    public void transfer(Long senderCardId, Long receiverCardId, String receiverCardNumber, BigDecimal amount, String context) {
        // Валідація вхідних даних
        if (amount == null) {
            throw new IllegalArgumentException("Сума переказу не вказана");
        }
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Сума має бути більше нуля");
        }

        // Завантажуємо sender з блокуванням (SELECT ... FOR UPDATE)
        CreditCard senderCard = cardRepository.findByIdForUpdate(senderCardId)
                .orElseThrow(() -> new IllegalArgumentException("Картка відправника не знайдена"));



        // Визначаємо receiver (може бути null для зовнішнього переказу)
        CreditCard receiverCard = null;
        if (receiverCardId != null) {
            // Блокуємо також картку отримувача, щоб уникнути race при зарахуванні
            receiverCard = cardRepository.findByIdForUpdate(receiverCardId)
                    .orElseThrow(() -> new IllegalArgumentException("Картка отримувача не знайдена"));



            // Забороняємо переказ на ту саму картку
            if (receiverCard.getId().equals(senderCard.getId())) {
                throw new IllegalArgumentException("Неможливо переказати на ту саму картку");
            }
        } else if (receiverCardNumber != null && !receiverCardNumber.isBlank()) {
            // Якщо вказано номер, спробуємо знайти картку в системі
            Optional<CreditCard> opt = cardRepository.findByCardNumber(receiverCardNumber);
            if (opt.isPresent()) {
                receiverCard = cardRepository.findByIdForUpdate(opt.get().getId())
                        .orElseThrow(() -> new IllegalArgumentException("Картка отримувача не знайдена (після пошуку по номеру)"));



                if (receiverCard.getId().equals(senderCard.getId())) {
                    throw new IllegalArgumentException("Неможливо переказати на ту саму картку");
                }
            } else {
                // receiverCard залишається null — це зовнішній переказ, збережемо номер у Payment
            }
        } else {
            throw new IllegalArgumentException("Картка отримувача не вказана");
        }

        // Розрахунок комісії: 1% + 5.00, округлення до 2 знаків
        BigDecimal commission = amount.multiply(new BigDecimal("0.01"))
                .setScale(2, RoundingMode.HALF_UP)
                .add(new BigDecimal("5.00"))
                .setScale(2, RoundingMode.HALF_UP);

        BigDecimal total = amount.add(commission).setScale(2, RoundingMode.HALF_UP);

        // Перевірка балансу
        if (senderCard.getBalance().compareTo(total) < 0) {
            throw new IllegalArgumentException("Недостатньо коштів для переказу з урахуванням комісії");
        }

        // Оновлюємо баланси
        senderCard.setBalance(senderCard.getBalance().subtract(total).setScale(2, RoundingMode.HALF_UP));
        cardRepository.save(senderCard);

        if (receiverCard != null) {
            receiverCard.setBalance(receiverCard.getBalance().add(amount).setScale(2, RoundingMode.HALF_UP));
            cardRepository.save(receiverCard);
        }

        // Зберігаємо Payment з контекстом
        Payment payment = new Payment();
        payment.setSenderCard(senderCard);
        payment.setReceiverCard(receiverCard);
        payment.setReceiverCardNumber(receiverCardNumber);
        payment.setAmount(amount.setScale(2, RoundingMode.HALF_UP));
        payment.setCommission(commission);
        payment.setContext(context);
        paymentRepository.save(payment);

        // Запис транзакцій (історія) з контекстом
        Transaction senderTransaction = new Transaction(senderCard.getUser(), senderCard,
                TransactionType.СПИСАННЯ, total);
        senderTransaction.setContext(context);
        transactionRepository.save(senderTransaction);

        if (receiverCard != null) {
            Transaction receiverTransaction = new Transaction(receiverCard.getUser(), receiverCard,
                    TransactionType.НАДХОДЖЕННЯ, amount.setScale(2, RoundingMode.HALF_UP));
            receiverTransaction.setContext(context);
            transactionRepository.save(receiverTransaction);
        }

        // Метод завершиться комітом транзакції; при RuntimeException буде rollback.
    }
}

