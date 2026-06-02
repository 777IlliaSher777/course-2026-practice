package ua.com.kisit.course2026practice.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ua.com.kisit.course2026practice.entity.SupportMessage;
import ua.com.kisit.course2026practice.repository.SupportRepository;
import ua.com.kisit.course2026practice.entity.User;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SupportService {

    private final SupportRepository supportRepository;

    public SupportService(SupportRepository supportRepository) {
        this.supportRepository = supportRepository;
    }

    /**
     * Зберегти нове повідомлення від клієнта
     * Якщо поле message пусте, підставляється текст із type
     */
    @Transactional
    public SupportMessage saveMessage(String type, String message, User user) {
        // якщо повідомлення пусте, підставляємо значення з типу
        String finalMessage;
        if (message == null || message.trim().isEmpty()) {
            switch (type) {
                case "UNBLOCK_CARD" -> finalMessage = "Розблокування картки";
                case "UNBLOCK_ACCOUNT" -> finalMessage = "Розблокування акаунта";
                default -> finalMessage = "Інше";
            }
        } else {
            finalMessage = message;
        }

        SupportMessage supportMessage = new SupportMessage();
        supportMessage.setType(type);
        supportMessage.setMessage(finalMessage);
        supportMessage.setUsername(user.getUsername());
        supportMessage.setLastName(user.getLastName());
        supportMessage.setResolved(false);
        supportMessage.setCreatedAt(LocalDateTime.now());
        supportMessage.setUserId(user.getId());

        return supportRepository.save(supportMessage);
    }

    /**
     * Позначити повідомлення як виконане (resolved)
     */
    @Transactional
    public void resolveMessage(Long id) {
        SupportMessage msg = supportRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Повідомлення не знайдено"));
        msg.setResolved(true);
        supportRepository.save(msg);
    }

    /**
     * Отримати всі невиконані повідомлення (для адміна)
     */
    public List<SupportMessage> getActiveMessages() {
        return supportRepository.findByResolvedFalse();
    }

    /**
     * Отримати всі повідомлення користувача
     */
    public List<SupportMessage> getMessagesByUser(String username) {
        return supportRepository.findByUsername(username);
    }
}
