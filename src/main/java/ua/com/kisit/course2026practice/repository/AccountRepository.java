package ua.com.kisit.course2026practice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;
import ua.com.kisit.course2026practice.entity.Account;

import java.util.Optional;
import java.util.List;

public interface AccountRepository extends JpaRepository<Account, Long> {

    // Знайти акаунт за userId
    Optional<Account> findByUserId(Long userId);

    // Отримати всі заблоковані акаунти
    List<Account> findByBlockedTrue();

    // Отримати всі активні акаунти
    List<Account> findByBlockedFalse();

    // Заблокувати акаунт
    @Transactional
    @Modifying
    @Query("UPDATE Account a SET a.blocked = true WHERE a.userId = :userId")
    void blockAccount(Long userId);

    // Розблокувати акаунт
    @Transactional
    @Modifying
    @Query("UPDATE Account a SET a.blocked = false WHERE a.userId = :userId")
    void unblockAccount(Long userId);
}
