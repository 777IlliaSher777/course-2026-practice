package ua.com.kisit.course2026practice.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "support_messages")
public class SupportMessage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Тип запиту: UNBLOCK_CARD, UNBLOCK_ACCOUNT, OTHER
    @Column(nullable = false, length = 50)
    private String type;

    // Текст повідомлення
    @Column(nullable = false, length = 500)
    private String message;

    // Логін користувача
    @Column(nullable = false, length = 100)
    private String username;

    // Прізвище користувача
    @Column(nullable = false, length = 100)
    private String lastName;

    // Ідентифікатор користувача
    @Column(name = "user_id", nullable = false)
    private Long userId;

    // Чи виконано повідомлення (адмін відмітив як resolved)
    @Column(nullable = false)
    private boolean resolved = false;

    // Дата створення повідомлення
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    // --- Constructors ---
    public SupportMessage() {}

    public SupportMessage(String type, String message, String username, String lastName, Long userId) {
        this.type = type;
        this.message = message;
        this.username = username;
        this.lastName = lastName;
        this.userId = userId;
        this.resolved = false;
        this.createdAt = LocalDateTime.now();
    }

    // --- Getters & Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public boolean isResolved() { return resolved; }
    public void setResolved(boolean resolved) { this.resolved = resolved; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
