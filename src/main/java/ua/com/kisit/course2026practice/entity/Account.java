package ua.com.kisit.course2026practice.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "accounts")
public class Account {

    @Id
    @Column(name = "user_id")
    private Long userId; // PRIMARY KEY = user_id

    @Column(nullable = false)
    private boolean blocked = false;

    @OneToOne
    @MapsId
    @JoinColumn(name = "user_id")
    private User user;

    public Account() {}

    // --- Getters & Setters ---
    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public boolean isBlocked() {
        return blocked;
    }

    public void setBlocked(boolean blocked) {
        this.blocked = blocked;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
