package ua.com.kisit.course2026practice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ua.com.kisit.course2026practice.entity.PaymentGoods;

import java.util.List;

@Repository
public interface PaymentGoodsRepository extends JpaRepository<PaymentGoods, Long> {

    // знайти всі платежі конкретного користувача
    List<PaymentGoods> findByUser_Id(Long userId);

    // знайти всі платежі по конкретній картці
    List<PaymentGoods> findByCard_Id(Long cardId);

    // знайти всі платежі по категорії (наприклад "Електроніка та техніка")
    List<PaymentGoods> findByServiceCategory(String serviceCategory);
}
