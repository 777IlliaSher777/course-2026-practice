package ua.com.kisit.course2026practice.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ua.com.kisit.course2026practice.service.AdminService;
import ua.com.kisit.course2026practice.service.SupportService;
import ua.com.kisit.course2026practice.entity.User;
import ua.com.kisit.course2026practice.entity.CreditCard;
import ua.com.kisit.course2026practice.entity.SupportMessage;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final AdminService adminService;
    private final SupportService supportService;

    public AdminController(AdminService adminService, SupportService supportService) {
        this.adminService = adminService;
        this.supportService = supportService;
    }

    // --- Домашня сторінка адміністратора ---
    @GetMapping("/home")
    public String adminHome(Model model) {
        model.addAttribute("users", adminService.getAllClients());
        model.addAttribute("supportMessages", supportService.getActiveMessages()); // додано список повідомлень
        return "admin/home"; // src/main/resources/templates/admin/home.ftl
    }

    // --- Список користувачів (тільки клієнти) ---
    @GetMapping("/users")
    @ResponseBody
    public List<User> getAllClients() {
        return adminService.getAllClients();
    }

    // --- Пошук користувачів за логіном або прізвищем ---
    @GetMapping("/search")
    @ResponseBody
    public List<Map<String, Object>> searchUser(@RequestParam String query) {
        List<User> users = adminService.findByUsernameOrLastName(query);
        return users.stream()
                .map(u -> Map.of(
                        "user", u,
                        "cards", adminService.getCardsByUserId(u.getId())
                ))
                .collect(Collectors.toList());
    }

    // --- Блокування акаунта ---
    @PostMapping("/block/{userId}")
    @ResponseBody
    public String blockUser(@PathVariable Long userId) {
        adminService.blockUser(userId);
        return "Акаунт заблоковано";
    }

    // --- Розблокування акаунта ---
    @PostMapping("/unblock/{userId}")
    @ResponseBody
    public String unblockUser(@PathVariable Long userId) {
        adminService.unblockUser(userId);
        return "Акаунт розблоковано";
    }

    // --- Розблокування картки ---
    @PostMapping("/unblock-card/{cardId}")
    @ResponseBody
    public String unblockCard(@PathVariable Long cardId) {
        adminService.unblockCard(cardId);
        return "Картку розблоковано";
    }

    // --- Позначити повідомлення як виконане ---
    @PostMapping("/support/resolve/{id}")
    public String resolveMessage(@PathVariable Long id) {
        supportService.resolveMessage(id);
        return "redirect:/admin/home";
    }
}
