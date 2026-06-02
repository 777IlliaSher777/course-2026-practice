// password-confirm.js
document.addEventListener("DOMContentLoaded", function() {
    const form = document.getElementById("registerForm");
    const password = document.getElementById("password");
    const confirmPassword = document.getElementById("confirmPassword");
    const passwordError = document.getElementById("passwordError");
    const confirmPasswordError = document.getElementById("confirmPasswordError");

    form.addEventListener("submit", function(event) {
        let valid = true;

        // Очистка повідомлень
        passwordError.textContent = "";
        confirmPasswordError.textContent = "";

        // Перевірка заповненості пароля
        if (password.value.trim() === "") {
            passwordError.textContent = "Заповніть поле Пароль";
            valid = false;
        }

        // Перевірка заповненості підтвердження пароля
        if (confirmPassword.value.trim() === "") {
            confirmPasswordError.textContent = "Заповніть поле Підтвердження пароля";
            valid = false;
        }

        // Перевірка збігу паролів (тільки якщо обидва заповнені)
        if (password.value.trim() !== "" && confirmPassword.value.trim() !== "" &&
            password.value !== confirmPassword.value) {
            confirmPasswordError.textContent = "Паролі не співпадають!";
            valid = false;
        }

        // Якщо є помилки — блокуємо відправку форми
        if (!valid) {
            event.preventDefault();
            console.error("Форма не відправлена через помилки"); // видно в консолі
        }
    });
});
