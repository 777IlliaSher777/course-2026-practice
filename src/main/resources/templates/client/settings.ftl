<!DOCTYPE html>
<html lang="uk">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Налаштування</title>
    <script src="/js/settings.js" defer></script>
    <link rel="stylesheet" href="/css/home.css">
    <link rel="stylesheet" href="/css/settings.css">
</head>
<body>

<!-- Ліва панель -->
<aside class="sidebar" role="navigation" aria-label="Головне меню">
    <h2><img src="/images/card-icon.jpg" alt="Card" class="logo-icon">СИСТЕМА ПЛАТЕЖІВ</h2>
    <ul>
        <li><a href="/client/home">Головна</a></li>
        <li><a href="/client/cards">Мої картки</a></li>
        <li><a href="#" id="sidebar-transfer">Переказ з картки на картку</a></li>
        <li><a href="#" id="sidebar-iban">Переказ на IBAN</a></li>
        <li><a href="#" id="sidebar-goods">Оплата товарів та послуг</a></li>
        <li><a href="/transactions">Історія</a></li>
        <li><a href="/client/support">Підтримка</a></li>
        <li><a href="/settings">Налаштування</a></li>
        <li><a href="/auth/logout">Вийти</a></li>
    </ul>
</aside>

<!-- Основна частина -->
<main class="main-content" role="main">
    <header class="header">
        <h1>Налаштування профілю</h1>
    </header>

    <!-- Вибір аватарки -->
    <section class="settings-block" aria-label="Вибір аватарки">
        <h3>Оберіть аватарку</h3>
        <div class="avatar-options">
            <img src="/images/avatar1.png" class="avatar-choice" data-value="avatar1">
            <img src="/images/avatar2.png" class="avatar-choice" data-value="avatar2">
            <img src="/images/avatar3.png" class="avatar-choice" data-value="avatar3">
            <img src="/images/avatar4.png" class="avatar-choice" data-value="avatar4">
            <img src="/images/avatar5.png" class="avatar-choice" data-value="avatar5">
            <img src="/images/avatar6.png" class="avatar-choice" data-value="avatar6">
        </div>
    </section>

    <!-- Вибір теми -->
    <section class="settings-block" aria-label="Вибір теми">
        <h3>Тема сайту</h3>
        <button id="theme-light">Світла</button>
        <button id="theme-dark">Темна</button>
    </section>

    <!-- Збереження -->
    <section class="settings-block">
        <button id="saveSettings" class="btn-primary">Зберегти налаштування</button>
    </section>
</main>

<!-- Права панель профілю -->
<aside class="profile" role="complementary" aria-label="Профіль користувача">
    <div class="profile-box">
        <img id="profile-icon" src="/images/user-icon.png" alt="User" class="profile-icon">
        <h3>${user.firstName!''} ${user.lastName!''}</h3>
        <p>Логін: ${user.username!''}</p>
        <p>Email: ${user.email!''}</p>
        <p>Роль: ${user.role!''}</p>
    </div>
</aside>

<!-- Футер -->
<footer class="footer" role="contentinfo">
    © 2026 СИСТЕМА ПЛАТЕЖІВ. Усі права захищені.
</footer>

</body>
</html>
