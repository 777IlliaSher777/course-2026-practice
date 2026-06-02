<html lang="uk">
<head>
    <meta charset="UTF-8">
    <title>Реєстрація</title>
    <link rel="stylesheet" href="/css/register.css">
    <script src="/js/password-confirm.js"></script>
    <script src="/js/register-validation.js"></script>
</head>
<body>
<header class="header">
    <div class="logo">
        <span class="icon">&#128179</span>
        <span class="title">СИСТЕМА ПЛАТЕЖІВ</span>
    </div>
</header>

<main class="main">
    <div class="register-box">
        <!-- Повернення до сторінки входу -->
        <a href="/auth/login" class="back-link">← Повернутися до входу</a>
        <h1>Реєстрація</h1>

        <!-- ВАЖЛИВО: action="/auth/register", name атрибути збігаються з AuthController -->
        <form id="registerForm" action="/auth/register" method="post">
            <label for="firstName">Ім’я</label>
            <input type="text" id="firstName" name="firstName" placeholder="Введіть ім’я">
            <div id="firstNameError" class="error-message"></div>

            <label for="lastName">Прізвище</label>
            <input type="text" id="lastName" name="lastName" placeholder="Введіть прізвище">
            <div id="lastNameError" class="error-message"></div>

            <label for="patronymic">По батькові</label>
            <input type="text" id="patronymic" name="patronymic" placeholder="Введіть по батькові">
            <div id="patronymicError" class="error-message"></div>

            <label for="email">Email</label>
            <input type="email" id="email" name="email" placeholder="Введіть email">
            <div id="emailError" class="error-message"></div>

            <label for="phoneNumber">Номер телефону</label>
            <input type="tel" id="phoneNumber" name="phoneNumber" placeholder="+380XXXXXXXXX">
            <div id="phoneError" class="error-message"></div>

            <label for="username">Логін</label>
            <input type="text" id="username" name="username" placeholder="Введіть логін">
            <div id="usernameError" class="error-message"></div>

            <label for="password">Пароль</label>
            <input type="password" id="password" name="password" placeholder="Введіть пароль">
            <div id="passwordError" class="error-message"></div>

            <label for="confirmPassword">Підтвердження пароля</label>
            <input type="password" id="confirmPassword" name="confirmPassword" placeholder="Повторіть пароль">
            <div id="confirmPasswordError" class="error-message"></div>

            <button type="submit" class="btn-login">Зареєструватися</button>
        </form>
    </div>
</main>

<footer class="footer">
    © 2026 СИСТЕМА ПЛАТЕЖІВ. Усі права захищені.
</footer>
</body>
</html>
