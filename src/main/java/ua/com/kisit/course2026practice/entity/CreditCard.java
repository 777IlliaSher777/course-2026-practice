package ua.com.kisit.course2026practice.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "credit_cards")
public class CreditCard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "card_number", nullable = false, unique = true, length = 19)
    private String cardNumber;

    @Column(name = "expiry", nullable = false, length = 5)
    private String expiry; // формат MM/YY

    @Column(nullable = false)
    private boolean blocked = false;

    @Column(nullable = false, length = 3)
    private String cvv;

    @Column(name = "type")
    private String type; // VISA / MASTERCARD

    @Column(name = "iban", length = 34, unique = true)
    private String iban;

    @Column(name = "background_image")
    private String backgroundImage;

    @Column(name = "balance", nullable = false, precision = 15, scale = 2)
    private BigDecimal balance = BigDecimal.ZERO; // баланс картки

    @Column(name = "currency", length = 3, nullable = false)
    private String currency = "UAH"; // валюта картки (UAH, USD, EUR, GBP, CNY)

    // Зв’язок з користувачем
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    @JsonBackReference
    private User user;

    // --- Constructors ---
    public CreditCard() {}

    public CreditCard(String cardNumber, String expiry, String cvv, String type,
                      String iban, User user,
                      BigDecimal balance, String currency) {
        this.cardNumber = cardNumber;
        this.expiry = expiry;
        this.cvv = cvv;
        this.type = type;
        this.iban = iban;
        this.user = user;
        this.balance = balance != null ? balance : BigDecimal.ZERO;
        this.currency = currency != null ? currency : "UAH";
    }

    // --- Getters & Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCardNumber() { return cardNumber; }
    public void setCardNumber(String cardNumber) { this.cardNumber = cardNumber; }

    public String getExpiry() { return expiry; }
    public void setExpiry(String expiry) { this.expiry = expiry; }

    public boolean isBlocked() { return blocked; }
    public void setBlocked(boolean blocked) { this.blocked = blocked; }

    public String getCvv() { return cvv; }
    public void setCvv(String cvv) { this.cvv = cvv; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getIban() { return iban; }
    public void setIban(String iban) { this.iban = iban; }

    public String getBackgroundImage() { return backgroundImage; }
    public void setBackgroundImage(String backgroundImage) { this.backgroundImage = backgroundImage; }

    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance != null ? balance : BigDecimal.ZERO; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency != null ? currency : "UAH"; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}

