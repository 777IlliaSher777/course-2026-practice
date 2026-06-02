package ua.com.kisit.course2026practice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ua.com.kisit.course2026practice.entity.Payment;

import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

    // Знайти всі платежі за карткою відправника
    List<Payment> findBySenderCardId(Long senderCardId);

    // Знайти всі платежі за карткою отримувача
    List<Payment> findByReceiverCardId(Long receiverCardId);

    // Знайти всі платежі за номером картки отримувача (якщо вона не в системі)
    List<Payment> findByReceiverCardNumber(String receiverCardNumber);
}
