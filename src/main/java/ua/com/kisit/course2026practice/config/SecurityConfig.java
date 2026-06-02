package ua.com.kisit.course2026practice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    // --- Шифрування паролів ---
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // --- AuthenticationManager для логіну ---
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    // --- Основна конфігурація безпеки ---
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // вимикаємо CSRF для простоти
                .authorizeHttpRequests(auth -> auth
                        // Доступні всім
                        .requestMatchers("/auth/login", "/auth/register", "/css/**", "/js/**").permitAll()
                        // Адмінські сторінки
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        // Клієнтські сторінки
                        .requestMatchers("/client/**").hasRole("CLIENT")
                        // Все інше тільки після входу
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/auth/login") // GET сторінка логіну (client/login.ftl)
                        .loginProcessingUrl("/login") // POST обробляє Spring Security
                        .usernameParameter("username")
                        .passwordParameter("password")
                        .defaultSuccessUrl("/redirectByRole", true)
                        .failureUrl("/auth/login?error=true")
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/auth/logout")
                        .logoutSuccessUrl("/auth/login?logout=true")
                        .permitAll()
                );

        return http.build();
    }
}
