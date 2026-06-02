package ua.com.kisit.course2026practice.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.com.kisit.course2026practice.entity.User;
import ua.com.kisit.course2026practice.repository.UserRepository;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder; // для кодування паролів

    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // --- Знайти користувача по username (кидає виняток якщо нема) ---
    public User findByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
    }

    // --- Реєстрація нового користувача ---
    public User registerUser(String username, String firstName, String lastName,
                             String patronymic, String email, String phoneNumber,
                             String password, String role) {
        if (userRepository.existsByUsername(username)) {
            throw new IllegalArgumentException("Username already exists");
        }
        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("Email already exists");
        }

        User user = new User();
        user.setUsername(username);
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setPatronymic(patronymic);
        user.setEmail(email);
        user.setPhoneNumber(phoneNumber);
        user.setPassword(passwordEncoder.encode(password)); // хешуємо пароль
        user.setRole(role);
        user.setEnabled(true);
        user.setBlocked(false);

        return userRepository.save(user);
    }

    // --- Перевірка пароля ---
    public boolean checkPassword(User user, String rawPassword) {
        return passwordEncoder.matches(rawPassword, user.getPassword());
    }

    // --- Отримати користувача по ID ---
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    // --- Отримати користувача по username ---
    public Optional<User> getUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    // --- Отримати користувача по email ---
    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    // --- Отримати всіх користувачів ---
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // --- Блокування користувача ---
    public void blockUser(Long userId) {
        userRepository.findById(userId).ifPresent(user -> {
            user.setBlocked(true);
            userRepository.save(user);
        });
    }

    // --- Розблокування користувача ---
    public void unblockUser(Long userId) {
        userRepository.findById(userId).ifPresent(user -> {
            user.setBlocked(false);
            userRepository.save(user);
        });
    }

    // --- Видалення користувача ---
    public void deleteUser(Long userId) {
        userRepository.deleteById(userId);
    }
}
