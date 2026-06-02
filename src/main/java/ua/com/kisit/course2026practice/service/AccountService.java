package ua.com.kisit.course2026practice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ua.com.kisit.course2026practice.entity.Account;
import ua.com.kisit.course2026practice.entity.User;
import ua.com.kisit.course2026practice.repository.AccountRepository;
import ua.com.kisit.course2026practice.repository.UserRepository;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private UserRepository userRepository;

    // Отримати акаунт користувача (1:1)
    public Account getAccountByUser(Long userId) {
        return accountRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("Account not found"));
    }

    // Створити новий акаунт (тільки user_id + blocked)
    public Account createAccount(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        Account account = new Account();
        account.setUser(user);
        account.setBlocked(false);

        return accountRepository.save(account);
    }

    // Заблокувати акаунт
    public Account blockAccount(Long userId) {
        Account account = accountRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("Account not found"));
        account.setBlocked(true);
        return accountRepository.save(account);
    }

    // Розблокувати акаунт
    public Account unblockAccount(Long userId) {
        Account account = accountRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("Account not found"));
        account.setBlocked(false);
        return accountRepository.save(account);
    }
}
