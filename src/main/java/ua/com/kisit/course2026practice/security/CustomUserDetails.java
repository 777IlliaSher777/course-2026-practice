package ua.com.kisit.course2026practice.security;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import ua.com.kisit.course2026practice.entity.User;

import java.util.Collection;
import java.util.Collections;

public class CustomUserDetails implements UserDetails {

    private final User user;

    public CustomUserDetails(User user) {
        this.user = user;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + user.getRole()));
    }

    @Override
    public String getPassword() {
        return user.getPassword();
    }

    @Override
    public String getUsername() {
        return user.getUsername();
    }

    // --- Основні перевірки стану акаунта ---
    @Override
    public boolean isAccountNonExpired() {
        return true; // ми не використовуємо термін дії акаунта
    }

    @Override
    public boolean isAccountNonLocked() {
        return !user.isBlocked(); // якщо blocked = true → акаунт заблокований
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true; // ми не використовуємо термін дії пароля
    }

    @Override
    public boolean isEnabled() {
        return user.isEnabled(); // поле enabled у User
    }

    // --- Додатково, щоб уникнути помилок ---
    public Long getId() {
        return user.getId();
    }

    public String getEmail() {
        return user.getEmail();
    }

    public String getRole() {
        return user.getRole();
    }

    public boolean isBlocked() {
        return user.isBlocked();
    }
}

