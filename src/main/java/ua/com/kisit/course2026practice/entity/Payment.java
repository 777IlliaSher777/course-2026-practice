package ua.com.kisit.course2026practice.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // картка відправника
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sender_card_id", nullable = false)
    private CreditCard senderCard;

    // картка отримувача (може бути null, якщо введено тільки номер)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "receiver_card_id")
    private CreditCard receiverCard;

    @Column(name = "receiver_card_number", length = 19)
    private String receiverCardNumber;

    @Column(name = "amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal amount;

    @Column(name = "commission", nullable = false, precision = 15, scale = 2)
    private BigDecimal commission;

    @Column(name = "timestamp", nullable = false)
    private LocalDateTime timestamp = LocalDateTime.now();

    // Контекст операції (наприклад: "Переказ з картки на картку", "Переказ на IBAN", "Покупки в онлайн-магазині")
    @Column(name = "context", length = 100)
    private String context;

    // --- Constructors ---
    public Payment() {}

    public Payment(CreditCard senderCard, CreditCard receiverCard, String receiverCardNumber,
                   BigDecimal amount, BigDecimal commission) {
        this.senderCard = senderCard;
        this.receiverCard = receiverCard;
        this.receiverCardNumber = receiverCardNumber;
        this.amount = amount;
        this.commission = commission;
        this.timestamp = LocalDateTime.now();
    }

    public Payment(CreditCard senderCard, CreditCard receiverCard, String receiverCardNumber,
                   BigDecimal amount, BigDecimal commission, String context) {
        this.senderCard = senderCard;
        this.receiverCard = receiverCard;
        this.receiverCardNumber = receiverCardNumber;
        this.amount = amount;
        this.commission = commission;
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

    public CreditCard getSenderCard() { return senderCard; }
    public void setSenderCard(CreditCard senderCard) { this.senderCard = senderCard; }

    public CreditCard getReceiverCard() { return receiverCard; }
    public void setReceiverCard(CreditCard receiverCard) { this.receiverCard = receiverCard; }

    public String getReceiverCardNumber() { return receiverCardNumber; }
    public void setReceiverCardNumber(String receiverCardNumber) { this.receiverCardNumber = receiverCardNumber; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public BigDecimal getCommission() { return commission; }
    public void setCommission(BigDecimal commission) { this.commission = commission; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public String getContext() { return context; }
    public void setContext(String context) { this.context = context; }
}
