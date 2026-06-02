package ua.com.kisit.course2026practice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ua.com.kisit.course2026practice.entity.SupportMessage;

import java.util.List;

@Repository
public interface SupportRepository extends JpaRepository<SupportMessage, Long> {

    // Отримати всі повідомлення, які ще не виконані (не resolved)
    List<SupportMessage> findByResolvedFalse();

    // Отримати всі повідомлення конкретного користувача
    List<SupportMessage> findByUsername(String username);

    // Отримати всі повідомлення за типом (наприклад, UNBLOCK_CARD, UNBLOCK_ACCOUNT)
    List<SupportMessage> findByType(String type);
}
