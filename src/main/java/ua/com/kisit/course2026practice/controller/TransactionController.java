package ua.com.kisit.course2026practice.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ua.com.kisit.course2026practice.service.TransactionService;

@Controller
@RequestMapping("/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    // --- Перегляд усіх транзакцій (для адміністратора) ---
    @GetMapping("/all")
    public String getAllTransactions(Model model) {
        model.addAttribute("transactions", transactionService.getAllTransactions());
        return "transactions/list"; // сторінка зі списком усіх транзакцій
    }

    // --- Перегляд транзакцій конкретного користувача ---
    @GetMapping("/user/{userId}")
    public String getUserTransactions(@PathVariable Long userId, Model model) {
        model.addAttribute("transactions", transactionService.getUserTransactions(userId));
        return "transactions/user-list"; // сторінка зі списком транзакцій користувача
    }
}
