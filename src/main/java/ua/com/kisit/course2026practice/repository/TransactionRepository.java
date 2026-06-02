package ua.com.kisit.course2026practice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ua.com.kisit.course2026practice.entity.Transaction;
import ua.com.kisit.course2026practice.entity.TransactionType;

import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    // Знайти всі транзакції користувача
    List<Transaction> findByUserId(Long userId);

    // Знайти всі транзакції картки
    List<Transaction> findByCardId(Long cardId);

    // Знайти всі транзакції певного типу (СПИСАННЯ / НАДХОДЖЕННЯ / ОПЛАТА)
    List<Transaction> findByType(TransactionType type);

    // Знайти всі транзакції користувача за типом
    List<Transaction> findByUserIdAndType(Long userId, TransactionType type);
}
