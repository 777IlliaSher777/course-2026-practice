package ua.com.kisit.course2026practice.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.com.kisit.course2026practice.entity.Transaction;
import ua.com.kisit.course2026practice.repository.TransactionRepository;

import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;

    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    /**
     * Отримати всі транзакції.
     * Використовуємо readOnly транзакцію для оптимізації.
     */
    @Transactional(readOnly = true)
    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    /**
     * Отримати транзакції конкретного користувача.
     * Використовуємо readOnly транзакцію для оптимізації.
     *
     * @param userId ідентифікатор користувача
     * @return список транзакцій користувача
     */
    @Transactional(readOnly = true)
    public List<Transaction> getUserTransactions(Long userId) {
        return transactionRepository.findByUserId(userId);
    }

    /**
     * Зберегти нову транзакцію (наприклад, для IBAN-переказу).
     */
    @Transactional
    public Transaction saveTransaction(Transaction transaction) {
        return transactionRepository.save(transaction);
    }
}
