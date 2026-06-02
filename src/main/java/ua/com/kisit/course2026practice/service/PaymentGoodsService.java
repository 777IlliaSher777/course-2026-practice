package ua.com.kisit.course2026practice.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.com.kisit.course2026practice.entity.*;
import ua.com.kisit.course2026practice.repository.*;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PaymentGoodsService {

    private final PaymentGoodsRepository paymentGoodsRepository;
    private final CardRepository cardRepository;
    private final TransactionService transactionService;
    private final UserRepository userRepository;

    public PaymentGoodsService(PaymentGoodsRepository paymentGoodsRepository,
                               CardRepository cardRepository,
                               TransactionService transactionService,
                               UserRepository userRepository) {
        this.paymentGoodsRepository = paymentGoodsRepository;
        this.cardRepository = cardRepository;
        this.transactionService = transactionService;
        this.userRepository = userRepository;
    }

    @Transactional
    public PaymentGoods makePayment(Long userId,
                                    Long cardId,
                                    String serviceCategory,
                                    String accountNumber,
                                    BigDecimal amount,
                                    String cvv) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("Користувач не знайдений"));

        CreditCard card = cardRepository.findByIdForUpdate(cardId)
                .orElseThrow(() -> new IllegalArgumentException("Картка не знайдена"));

        // --- перевірка CVV тільки для магазинів категорії "Електроніка та техніка" ---
        if (serviceCategory.equalsIgnoreCase("Rozetka")
                || serviceCategory.equalsIgnoreCase("Allo")
                || serviceCategory.equalsIgnoreCase("Foxtrot")
                || serviceCategory.equalsIgnoreCase("Comfy")) {
            if (cvv == null || !cvv.matches("\\d{3}")) {
                throw new IllegalArgumentException("Введіть коректний CVV (3 цифри).");
            }
            if (!card.getCvv().equals(cvv)) {
                throw new IllegalArgumentException("CVV не співпадає з даними картки.");
            }
        }

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Введіть коректну суму (більше 0).");
        }

        // розрахунок комісії 1% з округленням
        BigDecimal fee = amount.multiply(BigDecimal.valueOf(0.01))
                .setScale(2, RoundingMode.HALF_UP);
        BigDecimal total = amount.add(fee).setScale(2, RoundingMode.HALF_UP);

        if (card.getBalance().compareTo(total) < 0) {
            throw new IllegalArgumentException("Недостатньо коштів для оплати з урахуванням комісії.");
        }

        // списання коштів з округленням
        card.setBalance(card.getBalance().subtract(total).setScale(2, RoundingMode.HALF_UP));
        cardRepository.save(card);

        // створення запису про платіж
        PaymentGoods payment = new PaymentGoods();
        payment.setUser(user);
        payment.setCard(card);
        payment.setServiceCategory(serviceCategory);
        payment.setAccountNumber(accountNumber);
        payment.setAmount(amount.setScale(2, RoundingMode.HALF_UP));
        payment.setFee(fee);
        payment.setTotal(total);
        payment.setCvv(cvv);
        payment.setCreatedAt(LocalDateTime.now());
        payment.setStatus("SUCCESS");

        PaymentGoods saved = paymentGoodsRepository.save(payment);

        // --- додаємо транзакцію в історію ---
        Transaction tx = new Transaction(
                user,
                card,
                TransactionType.ОПЛАТА,
                total,
                "Оплата товарів та послуг"
        );
        transactionService.saveTransaction(tx);

        return saved;
    }

    // правильні методи для репозиторію
    public List<PaymentGoods> listByUser(Long userId) {
        return paymentGoodsRepository.findByUser_Id(userId);
    }

    public List<PaymentGoods> listByCard(Long cardId) {
        return paymentGoodsRepository.findByCard_Id(cardId);
    }

    public List<PaymentGoods> listByCategory(String category) {
        return paymentGoodsRepository.findByServiceCategory(category);
    }
}
