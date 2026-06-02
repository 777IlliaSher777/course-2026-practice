package ua.com.kisit.course2026practice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ua.com.kisit.course2026practice.entity.CreditCard;

import jakarta.persistence.LockModeType;
import java.util.List;
import java.util.Optional;

@Repository
public interface CardRepository extends JpaRepository<CreditCard, Long> {

    /**
     * Безпечний пошук картки по id з блокуванням запису для запису (SELECT ... FOR UPDATE).
     */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select c from CreditCard c where c.id = :id")
    Optional<CreditCard> findByIdForUpdate(@Param("id") Long id);

    /**
     * Пошук картки за номером
     */
    Optional<CreditCard> findByCardNumber(String cardNumber);

    /**
     * Пошук картки за IBAN
     */
    Optional<CreditCard> findByIban(String iban);

    /**
     * Пошук усіх карток користувача
     */
    List<CreditCard> findByUserId(Long userId);

    /**
     * Пошук усіх заблокованих карток
     */
    List<CreditCard> findByBlockedTrue();

    /**
     * Пошук усіх активних карток
     */
    List<CreditCard> findByBlockedFalse();

    // --- Додатково для адміністратора ---

    /**
     * Пошук карток користувача, які заблоковані
     */
    List<CreditCard> findByUserIdAndBlockedTrue(Long userId);

    /**
     * Пошук карток користувача, які активні
     */
    List<CreditCard> findByUserIdAndBlockedFalse(Long userId);

    /**
     * Пошук картки за номером, якщо вона заблокована
     */
    Optional<CreditCard> findByCardNumberAndBlockedTrue(String cardNumber);

    /**
     * Пошук картки за номером, якщо вона активна
     */
    Optional<CreditCard> findByCardNumberAndBlockedFalse(String cardNumber);

    // --- Додатково для клієнта ---

    /**
     * Пошук картки за id і userId (щоб клієнт міг працювати тільки зі своїми картками)
     */
    Optional<CreditCard> findByIdAndUserId(Long id, Long userId);

    /**
     * Пошук картки за id і userId, якщо вона активна
     */
    Optional<CreditCard> findByIdAndUserIdAndBlockedFalse(Long id, Long userId);

    /**
     * Пошук картки за id і userId, якщо вона заблокована
     */
    Optional<CreditCard> findByIdAndUserIdAndBlockedTrue(Long id, Long userId);
}
