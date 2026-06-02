package ua.com.kisit.course2026practice.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import ua.com.kisit.course2026practice.entity.User;
import ua.com.kisit.course2026practice.service.UserService;

@Controller
public class RedirectController {

    private final UserService userService;

    public RedirectController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/redirectByRole")
    public String redirectByRole(Authentication authentication) {
        if (authentication != null) {
            String username = authentication.getName();
            User user = userService.getUserByUsername(username)
                    .orElse(null);

            // якщо користувач знайдений і він заблокований
            if (user != null && user.isBlocked()) {
                return "redirect:/auth/login?blocked=true";
            }

            for (GrantedAuthority authority : authentication.getAuthorities()) {
                String role = authority.getAuthority();

                if ("ADMIN".equals(role) || "ROLE_ADMIN".equals(role)) {
                    return "redirect:/admin/home";
                } else if ("CLIENT".equals(role) || "ROLE_CLIENT".equals(role)) {
                    return "redirect:/client/home";
                }
            }
        }
        // Якщо щось пішло не так — повертаємо на логін
        return "redirect:/auth/login?error=true";
    }
}

