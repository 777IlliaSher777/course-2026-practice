package ua.com.kisit.course2026practice.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.com.kisit.course2026practice.entity.CreditCard;
import ua.com.kisit.course2026practice.entity.IbanTransfer;
import ua.com.kisit.course2026practice.entity.Transaction;
import ua.com.kisit.course2026practice.entity.TransactionType;
import ua.com.kisit.course2026practice.entity.User;
import ua.com.kisit.course2026practice.repository.CardRepository;
import ua.com.kisit.course2026practice.repository.IbanTransferRepository;
import ua.com.kisit.course2026practice.repository.UserRepository;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;

@Service
public class IbanTransferService {

    private final CardRepository cardRepository;
    private final IbanTransferRepository ibanTransferRepository;
    private final TransactionService transactionService;
    private final UserRepository userRepository;

    public IbanTransferService(CardRepository cardRepository,
                               IbanTransferRepository ibanTransferRepository,
                               TransactionService transactionService,
                               UserRepository userRepository) {
        this.cardRepository = cardRepository;
        this.ibanTransferRepository = ibanTransferRepository;
        this.transactionService = transactionService;
        this.userRepository = userRepository;
    }

    /**
     * Основна логіка переказу на IBAN.
     */
    @Transactional
    public IbanTransfer makeTransfer(Long userId,
                                     Long fromCardId,
                                     String iban,
                                     String recipientName,
                                     String recipientIdn,
                                     BigDecimal amount,
                                     BigDecimal fee,
                                     String purpose) {

        CreditCard senderCard = cardRepository.findByIdForUpdate(fromCardId)
                .orElseThrow(() -> new IllegalArgumentException("Карта відправника не знайдена"));

        CreditCard recipientCard = cardRepository.findByIban(iban)
                .orElseThrow(() -> new IllegalArgumentException("IBAN не знайдено у базі"));

        BigDecimal total = amount.add(fee);

        if (senderCard.getBalance().compareTo(total) < 0) {
            throw new IllegalArgumentException("Недостатньо коштів на карті відправника");
        }

        senderCard.setBalance(senderCard.getBalance().subtract(total));
        cardRepository.save(senderCard);

        recipientCard.setBalance(recipientCard.getBalance().add(amount));
        cardRepository.save(recipientCard);

        IbanTransfer transfer = new IbanTransfer();
        transfer.setUserId(userId);
        transfer.setFromCardId(fromCardId);
        transfer.setIban(iban);
        transfer.setRecipientName(recipientName);
        transfer.setRecipientIdn(recipientIdn);
        transfer.setAmount(amount);
        transfer.setFee(fee);
        transfer.setTotal(total);
        transfer.setPurpose(purpose);
        transfer.setCreatedAt(OffsetDateTime.now());
        transfer.setStatus("SUCCESS");

        IbanTransfer saved = ibanTransferRepository.save(transfer);

        // --- створюємо транзакції для історії ---
        User senderUser = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        User recipientUser = recipientCard.getUser();

        Transaction debit = new Transaction(
                senderUser,
                senderCard,
                TransactionType.СПИСАННЯ,
                total,
                "Переказ на IBAN"
        );
        transactionService.saveTransaction(debit);

        Transaction credit = new Transaction(
                recipientUser,
                recipientCard,
                TransactionType.НАДХОДЖЕННЯ,
                amount,
                "Переказ на IBAN"
        );
        transactionService.saveTransaction(credit);

        System.out.println(
                "DEBIT = " + TransactionType.СПИСАННЯ
        );

        System.out.println(
                "CREDIT = " + TransactionType.НАДХОДЖЕННЯ
        );

        return saved;
    }

    @Transactional
    public IbanTransfer createIbanTransfer(Long userId, IbanTransfer transferData) {
        return makeTransfer(
                userId,
                transferData.getFromCardId(),
                transferData.getIban(),
                transferData.getRecipientName(),
                transferData.getRecipientIdn(),
                transferData.getAmount(),
                transferData.getFee(),
                transferData.getPurpose()
        );
    }

    public List<IbanTransfer> listByUser(Long userId) {
        return ibanTransferRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }

    public List<IbanTransfer> listByFromCard(Long fromCardId) {
        return ibanTransferRepository.findByFromCardIdOrderByCreatedAtDesc(fromCardId);
    }
}
