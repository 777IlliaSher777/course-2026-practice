<html lang="uk">
<head>
    <meta charset="UTF-8">
    <title>Вхід в систему</title>
    <link rel="stylesheet" href="/css/login.css">
    <link rel="stylesheet" href="/css/forms.css">
    <script src="/js/support.js" defer></script>
    <script src="/js/client-validation.js"></script>
</head>
<body>
<header class="header">
    <div class="logo">
        <span class="icon">&#128179</span>
        <span class="title">СИСТЕМА ПЛАТЕЖІВ</span>
    </div>
</header>

<!-- Модальне вікно підтримки -->
<#include "supportForm.ftl">

<main class="main">
    <div class="login-box">
        <h1>Вхід в систему</h1>
        <!-- Форма логіну -->
        <form action="/login" method="post" id="loginForm">
            <label for="username">Логін</label>
            <input type="text" id="username" name="username" placeholder="Введіть логін">
            <div id="usernameError" class="error-message"></div>

            <label for="password">Пароль</label>
            <input type="password" id="password" name="password" placeholder="Введіть пароль">
            <div id="passwordError" class="error-message"></div>

            <button type="submit" class="btn-login">Увійти</button>
        </form>

        <div class="divider">
            <span>або</span>
        </div>

        <p class="register-text">Ще не маєте акаунту?</p>
        <a href="/auth/register" class="btn-register">Реєстрація</a>
    </div>
</main>

<!-- Модальне повідомлення -->
<div id="blockedModal" class="modal">
    <div class="modal-content">
        <span class="close" onclick="closeBlockedModal()">&times;</span>
        <p id="blockedMessage">
            <#if RequestParameters.blocked?? && RequestParameters.blocked?seq_contains("true")>
                Ваш акаунт був заблокований адміністратором.
            </#if>
        </p>
    </div>
</div>

<footer class="footer">
    © 2026 СИСТЕМА ПЛАТЕЖІВ. Усі права захищені.
</footer>

<script>
    // Додатково: відкривати модальне вікно по клавіші (наприклад, Ctrl+`)
    document.addEventListener('keydown', (event) => {
        if (event.ctrlKey && event.key.toLowerCase() === ".") {
            blockedMessage.textContent = "Ваш акаунт був заблокований адміністратором.";
            blockedModal.style.display = "block";
        }
    });
</script>
</body>
</html>
