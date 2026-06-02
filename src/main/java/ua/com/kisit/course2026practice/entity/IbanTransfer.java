package ua.com.kisit.course2026practice.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Objects;

@Entity
@Table(name = "iban_transfers")
public class IbanTransfer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "from_card_id", nullable = false)
    private Long fromCardId;

    @Column(nullable = false, length = 64)
    private String iban;

    @Column(name = "recipient_name", nullable = false, length = 255)
    private String recipientName;

    @Column(name = "recipient_idn", length = 64)
    private String recipientIdn;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal amount;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal fee;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal total;

    @Column(columnDefinition = "TEXT")
    private String purpose;

    @Column(nullable = false, length = 32)
    private String status = "pending";

    @Column(name = "created_at", columnDefinition = "TIMESTAMP")
    private OffsetDateTime createdAt = OffsetDateTime.now(ZoneOffset.UTC);

    public IbanTransfer() {}

    public IbanTransfer(Long userId,
                        Long fromCardId,
                        String iban,
                        String recipientName,
                        String recipientIdn,
                        BigDecimal amount,
                        BigDecimal fee,
                        BigDecimal total,
                        String purpose) {
        this.userId = userId;
        this.fromCardId = fromCardId;
        this.iban = iban;
        this.recipientName = recipientName;
        this.recipientIdn = recipientIdn;
        this.amount = amount;
        this.fee = fee;
        this.total = total;
        this.purpose = purpose;
        this.status = "pending";
        this.createdAt = OffsetDateTime.now(ZoneOffset.UTC);
    }

    // Getters / Setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getFromCardId() { return fromCardId; }
    public void setFromCardId(Long fromCardId) { this.fromCardId = fromCardId; }

    public String getIban() { return iban; }
    public void setIban(String iban) { this.iban = iban != null ? iban.trim() : null; }

    public String getRecipientName() { return recipientName; }
    public void setRecipientName(String recipientName) { this.recipientName = recipientName; }

    public String getRecipientIdn() { return recipientIdn; }
    public void setRecipientIdn(String recipientIdn) { this.recipientIdn = recipientIdn; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public BigDecimal getFee() { return fee; }
    public void setFee(BigDecimal fee) { this.fee = fee; }

    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }

    public String getPurpose() { return purpose; }
    public void setPurpose(String purpose) { this.purpose = purpose; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }

    // equals / hashCode / toString

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof IbanTransfer)) return false;
        IbanTransfer that = (IbanTransfer) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "IbanTransfer{" +
                "id=" + id +
                ", userId=" + userId +
                ", fromCardId=" + fromCardId +
                ", iban='" + iban + '\'' +
                ", recipientName='" + recipientName + '\'' +
                ", amount=" + amount +
                ", fee=" + fee +
                ", total=" + total +
                ", status='" + status + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}
