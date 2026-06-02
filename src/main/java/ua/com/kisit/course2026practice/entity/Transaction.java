package ua.com.kisit.course2026practice.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // користувач, якому належить транзакція
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // картка, з якою пов’язана транзакція
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "card_id")
    private CreditCard card;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private TransactionType type; // СПИСАННЯ / НАДХОДЖЕННЯ / ОПЛАТА

    @Column(name = "amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal amount;

    @Column(name = "timestamp", nullable = false)
    private LocalDateTime timestamp = LocalDateTime.now();

    // Контекст операції (наприклад: "Переказ з картки на картку", "Переказ на IBAN", "Покупки в онлайн-магазині")
    @Column(name = "context", length = 100)
    private String context;

    // --- Constructors ---
    public Transaction() {}

    public Transaction(User user, CreditCard card, TransactionType type, BigDecimal amount) {
        this.user = user;
        this.card = card;
        this.type = type;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
    }

    public Transaction(User user, CreditCard card, TransactionType type, BigDecimal amount, String context) {
        this.user = user;
        this.card = card;
        this.type = type;
        this.amount = amount;
        this.context = context;
        this.timestamp = LocalDateTime.now();
    }

    @PrePersist
    protected void onCreate() {
        if (this.timestamp == null) {
            this.timestamp = LocalDateTime.now();
        }
    }

    // --- Getters & Setters ---
    public Long getId() { return id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public CreditCard getCard() { return card; }
    public void setCard(CreditCard card) { this.card = card; }

    public TransactionType getType() { return type; }
    public void setType(TransactionType type) { this.type = type; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public String getContext() { return context; }
    public void setContext(String context) { this.context = context; }
}
