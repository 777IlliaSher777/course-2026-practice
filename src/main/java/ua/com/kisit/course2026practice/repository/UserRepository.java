package ua.com.kisit.course2026practice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ua.com.kisit.course2026practice.entity.User;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Пошук користувача по username
    Optional<User> findByUsername(String username);

    // Пошук користувача по email
    Optional<User> findByEmail(String email);

    // Перевірка чи існує користувач з таким username
    boolean existsByUsername(String username);

    // Перевірка чи існує користувач з таким email
    boolean existsByEmail(String email);

    // Пошук користувача по id, якщо він заблокований
    Optional<User> findByIdAndBlockedTrue(Long id);

    // Пошук користувача по id, якщо він активний
    Optional<User> findByIdAndBlockedFalse(Long id);

    // --- Додатково для адміністратора ---

    // Пошук усіх користувачів за роллю
    List<User> findByRole(String role);

    // Пошук усіх клієнтів (регістр не враховується)
    List<User> findByRoleIgnoreCase(String role);

    // Пошук користувача по логіну (регістр не враховується)
    Optional<User> findByUsernameIgnoreCase(String username);

    // Пошук усіх користувачів по прізвищу (регістр не враховується)
    List<User> findAllByLastNameIgnoreCase(String lastName);
}
