package ua.com.kisit.course2026practice.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.com.kisit.course2026practice.entity.User;
import ua.com.kisit.course2026practice.entity.CreditCard;
import ua.com.kisit.course2026practice.repository.UserRepository;
import ua.com.kisit.course2026practice.repository.CardRepository;

import java.util.List;
import java.util.Optional;

@Service
public class AdminService {

    private final UserRepository userRepository;
    private final CardRepository cardRepository;

    public AdminService(UserRepository userRepository, CardRepository cardRepository) {
        this.userRepository = userRepository;
        this.cardRepository = cardRepository;
    }

    // --- Список клієнтів (без адміністраторів) ---
    public List<User> getAllClients() {
        return userRepository.findByRoleIgnoreCase("CLIENT");
    }

    // --- Пошук користувачів за логіном або прізвищем ---
    public List<User> findByUsernameOrLastName(String query) {
        // спочатку шукаємо за логіном
        Optional<User> byUsername = userRepository.findByUsernameIgnoreCase(query);
        if (byUsername.isPresent()) {
            return List.of(byUsername.get());
        }
        // якщо не знайдено за логіном — шукаємо всіх за прізвищем
        List<User> byLastName = userRepository.findAllByLastNameIgnoreCase(query);
        if (byLastName.isEmpty()) {
            throw new IllegalArgumentException("Користувача не знайдено");
        }
        return byLastName;
    }

    // --- Отримання карток конкретного користувача ---
    public List<CreditCard> getCardsByUserId(Long userId) {
        return cardRepository.findByUserId(userId);
    }

    // --- Блокування акаунта ---
    @Transactional
    public void blockUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("Користувача не знайдено"));
        if (!user.isBlocked()) {
            user.setBlocked(true);
            userRepository.save(user);
        }
    }

    // --- Розблокування акаунта ---
    @Transactional
    public void unblockUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("Користувача не знайдено"));
        if (user.isBlocked()) {
            user.setBlocked(false);
            userRepository.save(user);
        }
    }

    // --- Розблокування картки ---
    @Transactional
    public void unblockCard(Long cardId) {
        CreditCard card = cardRepository.findById(cardId)
                .orElseThrow(() -> new IllegalArgumentException("Картку не знайдено"));
        if (card.isBlocked()) {
            card.setBlocked(false);
            cardRepository.save(card);
        }
    }

    // --- Список усіх карток (для загального перегляду, якщо потрібно) ---
    public List<CreditCard> getAllCards() {
        return cardRepository.findAll();
    }
}
