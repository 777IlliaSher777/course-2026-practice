package ua.com.kisit.course2026practice.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ua.com.kisit.course2026practice.entity.User;
import ua.com.kisit.course2026practice.entity.CreditCard;
import ua.com.kisit.course2026practice.entity.Transaction;
import ua.com.kisit.course2026practice.service.UserService;
import ua.com.kisit.course2026practice.service.CardService;
import ua.com.kisit.course2026practice.service.TransactionService;

import java.security.Principal;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/client")
public class ClientController {

    private final UserService userService;
    private final CardService cardService;
    private final TransactionService transactionService;

    public ClientController(UserService userService,
                            CardService cardService,
                            TransactionService transactionService) {
        this.userService = userService;
        this.cardService = cardService;
        this.transactionService = transactionService;
    }

    // --- Домашня сторінка клієнта ---
    @GetMapping("/home")
    public String clientHome(Model model, Principal principal) {
        String username = principal.getName();
        User user = userService.getUserByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        if (user.isBlocked()) {
            model.addAttribute("blockedMessage", "Ваш акаунт був заблокований адміністратором.");
            return "client/blocked"; // окрема сторінка для заблокованих акаунтів
        }

        List<CreditCard> cards = cardService.getUserCards(user.getId());
        List<Transaction> transactions = transactionService.getUserTransactions(user.getId());

        model.addAttribute("user", user);
        model.addAttribute("cards", cards);
        model.addAttribute("transactions", transactions);

        return "client/home";
    }

    // --- Перегляд карток клієнта ---
    @GetMapping("/cards")
    public String viewCards(Model model, Principal principal) {
        String username = principal.getName();
        User user = userService.getUserByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        List<CreditCard> cards = cardService.getUserCards(user.getId());
        model.addAttribute("user", user);   // ← додати користувача
        model.addAttribute("cards", cards);

        return "client/cards";
    }


    // --- Блокування картки клієнтом ---
    @PostMapping("/cards/block/{cardId}")
    @ResponseBody
    public Map<String, String> blockCard(@PathVariable Long cardId, Principal principal) {
        String username = principal.getName();
        User user = userService.getUserByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        cardService.blockCard(user.getId(), cardId);
        return Map.of("message", "Картку заблоковано");
    }
}
