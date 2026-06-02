package ua.com.kisit.course2026practice.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ua.com.kisit.course2026practice.entity.User;
import ua.com.kisit.course2026practice.service.UserService;

import java.security.Principal;
import java.util.Optional;

@Controller
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    // --- Сторінка логіну (GET) ---
    @GetMapping("/login")
    public String loginPage() {
        // шаблон лежить у resources/templates/client/login.ftl
        return "client/login";
    }

    // --- Обробка логіну (POST) ---
    @PostMapping("/login")
    public String loginUser(@RequestParam("username") String username,
                            @RequestParam("password") String password,
                            Model model) {
        Optional<User> userOpt = userService.getUserByUsername(username);

        if (userOpt.isEmpty()) {
            model.addAttribute("usernameError", "Користувача з таким логіном не знайдено");
            return "client/login";
        }

        User user = userOpt.get();
        if (!userService.checkPassword(user, password)) {
            model.addAttribute("passwordError", "Неправильний пароль");
            return "client/login";
        }

        // --- Перевірка блокування ---
        if (user.isBlocked()) {
            model.addAttribute("blockedMessage", "Ваш акаунт був заблокований адміністратором.");
            return "client/login"; // залишаємо користувача на сторінці логіну
        }

        // якщо все ок → редірект на домашню сторінку
        return "redirect:/auth/home";
    }

    // --- Сторінка реєстрації (GET) ---
    @GetMapping("/register")
    public String registerPage() {
        // шаблон лежить у resources/templates/client/register.ftl
        return "client/register";
    }

    // --- Обробка реєстрації (POST) ---
    @PostMapping("/register")
    public String registerUser(@RequestParam("username") String username,
                               @RequestParam("firstName") String firstName,
                               @RequestParam("lastName") String lastName,
                               @RequestParam("patronymic") String patronymic,
                               @RequestParam("email") String email,
                               @RequestParam("phoneNumber") String phoneNumber,
                               @RequestParam("password") String password,
                               Model model) {
        try {
            userService.registerUser(username, firstName, lastName, patronymic,
                    email, phoneNumber, password, "CLIENT");
            model.addAttribute("successMessage", "Реєстрація успішна! Тепер увійдіть.");
            return "client/login"; // після реєстрації показуємо форму логіну
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "client/register";
        }
    }

    // --- Домашня сторінка після логіну ---
    @GetMapping("/home")
    public String homePage(Model model, Principal principal) {
        User user = userService.getUserByUsername(principal.getName())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        model.addAttribute("user", user);
        return "client/home"; // resources/templates/client/home.ftl
    }

    // --- Вихід (GET) ---
    @GetMapping("/logout")
    public String logoutPage() {
        return "auth/logout"; // resources/templates/auth/logout.ftl
    }
}
