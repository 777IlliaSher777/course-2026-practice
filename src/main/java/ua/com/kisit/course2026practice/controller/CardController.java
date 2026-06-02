package ua.com.kisit.course2026practice.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.com.kisit.course2026practice.entity.CreditCard;
import ua.com.kisit.course2026practice.entity.User;
import ua.com.kisit.course2026practice.repository.UserRepository;
import ua.com.kisit.course2026practice.service.CardService;

import java.math.BigDecimal;
import java.security.Principal;

@RestController
@RequestMapping("/client/cards")
public class CardController {

    private final CardService cardService;
    private final UserRepository userRepository;

    public CardController(CardService cardService, UserRepository userRepository) {
        this.cardService = cardService;
        this.userRepository = userRepository;
    }

    // --- Створення картки ---
    @PostMapping("/create")
    public ResponseEntity<CreditCard> createCard(@RequestBody CardRequest request,
                                                 Principal principal) {
        // отримуємо користувача з авторизації
        User user = userRepository.findByUsername(principal.getName())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        CreditCard card = cardService.createCard(
                user.getId(),
                request.getCardType(),
                request.getCardNumber(),
                request.getIban(),
                request.getExpiry(),
                BigDecimal.ZERO, // баланс при створенні
                request.getCurrency()
        );

        return ResponseEntity.ok(card);
    }

    // --- DTO для запиту ---
    public static class CardRequest {
        private String cardType;
        private String cardNumber;
        private String iban;
        private String expiry;
        private String currency;

        // getters & setters
        public String getCardType() { return cardType; }
        public void setCardType(String cardType) { this.cardType = cardType; }

        public String getCardNumber() { return cardNumber; }
        public void setCardNumber(String cardNumber) { this.cardNumber = cardNumber; }

        public String getIban() { return iban; }
        public void setIban(String iban) { this.iban = iban; }

        public String getExpiry() { return expiry; }
        public void setExpiry(String expiry) { this.expiry = expiry; }

        public String getCurrency() { return currency; }
        public void setCurrency(String currency) { this.currency = currency; }
    }
}
