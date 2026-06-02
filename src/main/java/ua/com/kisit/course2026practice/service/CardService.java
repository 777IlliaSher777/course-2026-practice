package ua.com.kisit.course2026practice.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.com.kisit.course2026practice.entity.CreditCard;
import ua.com.kisit.course2026practice.entity.User;
import ua.com.kisit.course2026practice.repository.CardRepository;
import ua.com.kisit.course2026practice.repository.UserRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Random;

@Service
@Transactional
public class CardService {

    private final CardRepository cardRepository;
    private final UserRepository userRepository;

    public CardService(CardRepository cardRepository,
                       UserRepository userRepository) {
        this.cardRepository = cardRepository;
        this.userRepository = userRepository;
    }

    // --- Створення картки ---
    public CreditCard createCard(Long userId, String type, String cardNumber,
                                 String iban, String expiry, BigDecimal balance,
                                 String currency) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        CreditCard card = new CreditCard();
        card.setCardNumber(cardNumber != null ? cardNumber : generateCardNumber(type));
        card.setCvv(generateCvv());
        card.setExpiry(expiry != null ? convertExpiry(expiry) : generateExpiryDate());
        card.setType(type);
        card.setIban(iban != null ? iban : generateIban());
        card.setBlocked(false);
        card.setUser(user);
        card.setBalance(balance != null ? balance : BigDecimal.ZERO);
        card.setCurrency(currency != null ? currency : "UAH");

        return cardRepository.save(card);
    }

    // --- Блокування картки клієнтом ---
    public CreditCard blockCard(Long userId, Long cardId) {
        CreditCard card = cardRepository.findByIdAndUserId(cardId, userId)
                .orElseThrow(() -> new IllegalArgumentException("Card not found or does not belong to this user"));

        if (card.isBlocked()) {
            throw new IllegalStateException("Card is already blocked");
        }

        card.setBlocked(true);
        return cardRepository.save(card);
    }

    // --- Розблокування картки адміністратором ---
    public CreditCard unblockCard(Long cardId) {
        CreditCard card = cardRepository.findById(cardId)
                .orElseThrow(() -> new IllegalArgumentException("Card not found"));

        if (!card.isBlocked()) {
            throw new IllegalStateException("Card is not blocked");
        }

        card.setBlocked(false);
        return cardRepository.save(card);
    }

    // --- Отримати всі картки користувача ---
    public List<CreditCard> getUserCards(Long userId) {
        return cardRepository.findByUserId(userId);
    }

    // --- Отримати активні картки користувача ---
    public List<CreditCard> getActiveUserCards(Long userId) {
        return cardRepository.findByUserIdAndBlockedFalse(userId);
    }

    // --- Отримати заблоковані картки користувача ---
    public List<CreditCard> getBlockedUserCards(Long userId) {
        return cardRepository.findByUserIdAndBlockedTrue(userId);
    }

    // --- Допоміжні методи ---
    private String generateCardNumber(String type) {
        if (type == null) {
            throw new IllegalArgumentException("Card type is required");
        }
        Random random = new Random();
        String prefix = type.equalsIgnoreCase("VISA") ? "4" : "5";
        StringBuilder number = new StringBuilder(prefix);
        while (number.length() < 16) {
            number.append(random.nextInt(10));
        }
        return number.toString();
    }

    private String generateCvv() {
        Random random = new Random();
        int cvv = 100 + random.nextInt(900);
        return String.valueOf(cvv);
    }

    // --- Генерація строку дії у форматі MM/YY ---
    private String generateExpiryDate() {
        LocalDate expiry = LocalDate.now().plusYears(4);
        String month = String.format("%02d", expiry.getMonthValue());
        String year = String.valueOf(expiry.getYear()).substring(2);
        return month + "/" + year;
    }

    // --- Конвертація з YYYY-MM у MM/YY ---
    private String convertExpiry(String input) {
        if (input == null || !input.contains("-")) return input;
        String[] parts = input.split("-");
        String year = parts[0].substring(2);
        String month = parts[1];
        return month + "/" + year;
    }

    private String generateIban() {
        Random random = new Random();
        StringBuilder iban = new StringBuilder("UA");
        while (iban.length() < 29) {
            iban.append(random.nextInt(10));
        }
        return iban.toString();
    }
}
