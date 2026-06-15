package ua.com.kisit.course2026practice.PasswordGenerator;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

public class PasswordGenerator {
    public static void main(String[] args) {
        PasswordEncoder encoder = new BCryptPasswordEncoder();

        // Паролі для двох адміністраторів
        String admin1Password = "Muzy4949";
        String admin2Password = "admin456";

        String hash1 = encoder.encode(admin1Password);
        String hash2 = encoder.encode(admin2Password);

        System.out.println("Admin1 password: " + admin1Password);
        System.out.println("Admin1 hash: " + hash1);

        System.out.println("Admin2 password: " + admin2Password);
        System.out.println("Admin2 hash: " + hash2);
    }
}
