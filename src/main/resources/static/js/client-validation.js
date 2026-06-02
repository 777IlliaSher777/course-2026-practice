document.addEventListener('DOMContentLoaded', () => {
    const form = document.getElementById('loginForm');

    form.addEventListener('submit', function (e) {
        let valid = true;
        document.querySelectorAll('.error-message').forEach(div => div.textContent = '');

        const usernameInput = document.getElementById('username');
        const passwordInput = document.getElementById('password');

        const username = usernameInput.value.trim();
        const password = passwordInput.value.trim();

        if (username === '') {
            document.getElementById('usernameError').textContent = 'Введіть логін';
            usernameInput.focus();
            valid = false;
        }

        if (password === '') {
            document.getElementById('passwordError').textContent = 'Введіть пароль';
            if (valid) passwordInput.focus();
            valid = false;
        } else if (password.length < 6) {
            document.getElementById('passwordError').textContent = 'Пароль має бути не менше 6 символів';
            if (valid) passwordInput.focus();
            valid = false;
        }

        if (!valid) {
            e.preventDefault();
        }
    });

    // --- показати модальне вікно тільки якщо є повідомлення від сервера ---
    const blockedModal = document.getElementById("blockedModal");
    const blockedMessage = document.getElementById("blockedMessage");

    if (blockedModal && blockedMessage) {
        const messageText = blockedMessage.textContent.trim();
        if (messageText !== "") {
            blockedModal.style.display = "block";
        }
    }

    // --- додатково: показати модальне вікно при натисканні клавіші ---
    document.addEventListener('keydown', (event) => {
        // наприклад, клавіша "B"
        if (event.key === "`" || event.key === ".") {
            blockedMessage.textContent = "Ваш акаунт був заблокований адміністратором.";
            blockedModal.style.display = "block";
        }
    });
});

function closeBlockedModal() {
    const modal = document.getElementById("blockedModal");
    if (modal) {
        modal.style.display = "none";
    }
}
