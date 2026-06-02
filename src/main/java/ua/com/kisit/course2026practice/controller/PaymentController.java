package ua.com.kisit.course2026practice.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ua.com.kisit.course2026practice.service.PaymentService;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Контролер для сторінки переказів (класична форма POST).
 * Після успішного переказу редірект на /client/home,
 * при помилці — повертаємося на сторінку форми з повідомленням.
 */
@Controller
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    // --- Форма переказу ---
    @GetMapping("/transfer")
    public String showTransferForm() {
        return "payments/transfer"; // шаблон у resources/templates/payments/transfer.ftl
    }

    // --- Виконати переказ (form-data) ---
    @PostMapping("/transfer")
    public String transfer(@RequestParam Long senderCardId,
                           @RequestParam(required = false) Long receiverCardId,
                           @RequestParam(required = false) String receiverCardNumber,
                           @RequestParam BigDecimal amount,
                           @RequestParam(required = false) String context,
                           Model model,
                           RedirectAttributes redirectAttributes) {
        try {
            // Нормалізація вхідних даних
            if (receiverCardNumber != null) {
                receiverCardNumber = receiverCardNumber.trim();
                if (receiverCardNumber.isEmpty()) {
                    receiverCardNumber = null;
                }
            }

            if (context != null) {
                context = context.trim();
                if (context.isEmpty()) {
                    context = null;
                }
            }

            if (amount == null) {
                throw new IllegalArgumentException("Сума переказу не вказана");
            }

            // Округляємо суму до 2 знаків перед передачею в сервіс
            amount = amount.setScale(2, RoundingMode.HALF_UP);

            // Виклик бізнес-логіки (всередині @Transactional)
            paymentService.transfer(senderCardId, receiverCardId, receiverCardNumber, amount, context);

            // Успіх — редірект на домашню сторінку клієнта з flash-повідомленням
            redirectAttributes.addFlashAttribute("successMessage", "Переказ виконано успішно!");
            return "redirect:/client/home";
        } catch (IllegalArgumentException ex) {
            // Очікувані помилки валідації/логіки — показуємо повідомлення на формі
            model.addAttribute("errorMessage", ex.getMessage());
            // Повертаємося на ту ж сторінку з формою, щоб користувач виправив помилку
            return "payments/transfer";
        } catch (Exception ex) {
            // Непередбачена помилка — логувати (якщо є логгер) і показати загальне повідомлення
            model.addAttribute("errorMessage", "Сталася помилка при виконанні переказу. Спробуйте пізніше.");
            return "payments/transfer";
        }
    }
}
