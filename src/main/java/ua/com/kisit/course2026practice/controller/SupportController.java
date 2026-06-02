package ua.com.kisit.course2026practice.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import ua.com.kisit.course2026practice.entity.User;
import ua.com.kisit.course2026practice.service.SupportService;
import ua.com.kisit.course2026practice.service.UserService;

import java.security.Principal;

@Controller
@RequestMapping("/client/support")
public class SupportController {

    private final SupportService supportService;
    private final UserService userService;

    public SupportController(SupportService supportService, UserService userService) {
        this.supportService = supportService;
        this.userService = userService;
    }

    /**
     * Обробка відправки повідомлення з модального вікна підтримки
     */
    @PostMapping("/send")
    public String sendSupport(@RequestParam String type,
                              @RequestParam String message,
                              Principal principal) {
        User user = userService.getUserByUsername(principal.getName())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        supportService.saveMessage(type, message, user);

        // після відправки повертаємо користувача на домашню сторінку
        return "redirect:/client/home";
    }
}
