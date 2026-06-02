// register-validation.js
document.addEventListener("DOMContentLoaded", function() {
    const form = document.getElementById("registerForm");

    form.addEventListener("submit", function(event) {
        let valid = true;

        // Очистка повідомлень
        document.querySelectorAll(".error-message").forEach(div => div.textContent = "");

        // Ім’я
        const firstName = document.getElementById("firstName").value.trim();
        if (firstName === "") {
            document.getElementById("firstNameError").textContent = "Заповніть поле Ім’я";
            valid = false;
        }

        // Прізвище
        const lastName = document.getElementById("lastName").value.trim();
        if (lastName === "") {
            document.getElementById("lastNameError").textContent = "Заповніть поле Прізвище";
            valid = false;
        }

        const patronymic = document.getElementById("patronymic").value.trim();
        if (patronymic === "") {
            console.error("Поле По батькові порожнє"); // видно у консолі
            document.getElementById("patronymicError").textContent = "Заповніть поле По батькові";
            valid = false;
        }

        // Email
        const email = document.getElementById("email").value.trim();
        if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email)) {
            document.getElementById("emailError").textContent = "Заповніть поле email";
            valid = false;
        }

        // Телефон
        const phone = document.getElementById("phoneNumber").value.trim();
        if (!/^\+380\d{9}$/.test(phone)) {
            document.getElementById("phoneError").textContent = "Телефон має бути у форматі +380XXXXXXXXX";
            valid = false;
        }

        // Логін
        const username = document.getElementById("username").value.trim();
        if (username === "") {
            document.getElementById("usernameError").textContent = "Заповніть поле Логін";
            valid = false;
        }

        // Пароль
        const password = document.getElementById("password").value;
        const confirmPassword = document.getElementById("confirmPassword").value;
        if (password === "") {
            document.getElementById("passwordError").textContent = "Заповніть поле Пароль";
            valid = false;
        }
        if (confirmPassword === "") {
            document.getElementById("confirmPasswordError").textContent = "Заповніть поле Підтвердження пароля";
            valid = false;
        }
        if (password && confirmPassword && password !== confirmPassword) {
            document.getElementById("confirmPasswordError").textContent = "Паролі не співпадають!";
            valid = false;
        }

        if (!valid) {
            event.preventDefault();
            console.error("Форма не відправлена через помилки");
        }
    });
});
