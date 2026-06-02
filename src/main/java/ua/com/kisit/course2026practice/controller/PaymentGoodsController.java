package ua.com.kisit.course2026practice.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ua.com.kisit.course2026practice.entity.PaymentGoods;
import ua.com.kisit.course2026practice.entity.User;
import ua.com.kisit.course2026practice.entity.CreditCard;
import ua.com.kisit.course2026practice.repository.UserRepository;
import ua.com.kisit.course2026practice.repository.CardRepository;
import ua.com.kisit.course2026practice.service.PaymentGoodsService;

import java.security.Principal;
import java.math.BigDecimal;
import java.util.List;

@Controller
@RequestMapping("/payments-goods")
public class PaymentGoodsController {

    private final PaymentGoodsService paymentGoodsService;
    private final UserRepository userRepository;
    private final CardRepository cardRepository;

    public PaymentGoodsController(PaymentGoodsService paymentGoodsService,
                                  UserRepository userRepository,
                                  CardRepository cardRepository) {
        this.paymentGoodsService = paymentGoodsService;
        this.userRepository = userRepository;
        this.cardRepository = cardRepository;
    }

    // показати форму оплати товарів та послуг
    @GetMapping("/form")
    public String showForm(Model model, @RequestParam Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("Користувач не знайдений"));
        List<CreditCard> cards = cardRepository.findByUserId(userId);

        model.addAttribute("user", user);
        model.addAttribute("cards", cards);

        return "payments-goods/form";
    }

    // виконати оплату (REST-відповідь для fetch)
    @PostMapping("/pay")
    @ResponseBody
    public ResponseEntity<?> makePayment(Principal principal,
                                         @RequestParam Long cardId,
                                         @RequestParam String serviceCategory,
                                         @RequestParam String accountNumber,
                                         @RequestParam BigDecimal amount,
                                         @RequestParam(required = false) String cvv) {
        try {
            User user = userRepository.findByUsername(principal.getName())
                    .orElseThrow(() -> new IllegalArgumentException("User not found"));

            PaymentGoods payment = paymentGoodsService.makePayment(
                    user.getId(), cardId, serviceCategory, accountNumber, amount, cvv
            );
            return ResponseEntity.ok(payment);
        } catch (IllegalArgumentException ex) {
            // повертаємо текст помилки у тілі відповіді, щоб фронт міг показати у span
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }

    // список платежів користувача
    @GetMapping("/list/{userId}")
    public String listPayments(@PathVariable Long userId, Model model) {
        model.addAttribute("payments", paymentGoodsService.listByUser(userId));
        return "payments-goods/list";
    }
}
