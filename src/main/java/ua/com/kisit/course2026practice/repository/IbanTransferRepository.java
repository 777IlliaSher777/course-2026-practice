package ua.com.kisit.course2026practice.repository;

import ua.com.kisit.course2026practice.entity.IbanTransfer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IbanTransferRepository extends JpaRepository<IbanTransfer, Long> {

    /**
     * Пошук усіх переказів за користувачем (відсортовані за датою створення).
     */
    List<IbanTransfer> findByUserIdOrderByCreatedAtDesc(Long userId);

    /**
     * Варіант з пагінацією для великої кількості записів користувача.
     */
    Page<IbanTransfer> findByUserIdOrderByCreatedAtDesc(Long userId, Pageable pageable);

    /**
     * Пошук усіх переказів за карткою відправника (відсортовані за датою створення).
     */
    List<IbanTransfer> findByFromCardIdOrderByCreatedAtDesc(Long fromCardId);

    /**
     * Варіант з пагінацією для великої кількості записів картки.
     */
    Page<IbanTransfer> findByFromCardIdOrderByCreatedAtDesc(Long fromCardId, Pageable pageable);

    /**
     * Пошук останнього переказу за IBAN (для автопідставлення даних).
     */
    Optional<IbanTransfer> findFirstByIbanOrderByCreatedAtDesc(String iban);
}
