<!DOCTYPE html>
<html lang="uk">
<head>
    <meta charset="UTF-8">
    <title>Адмін - Домашня сторінка</title>
    <link rel="stylesheet" href="/css/admin_home.css">
    <script src="/js/datetime.js" defer></script>
    <script src="/js/admin_home.js" defer></script>
</head>
<body>

<!-- Ліва панель -->
<aside class="sidebar" role="navigation" aria-label="Головне меню">
    <h2><img src="/images/card-icon.jpg" alt="Card" class="logo-icon">АДМІН ПАНЕЛЬ</h2>
    <ul>
        <li><a href="/admin/home">Головна</a></li>
        <li><a href="/auth/logout">Вийти</a></li>
    </ul>
</aside>

<!-- Основна частина -->
<main class="main-content" role="main">
    <header class="header">
        <h1>Ласкаво просимо, Адміністратор!</h1>
        <p id="datetime" aria-live="polite"></p>

        <!-- Пошук користувача -->
        <form class="search-form">
            <input type="text" name="query" placeholder="Введіть логін або прізвище" required>
            <button type="submit">🔍 Пошук</button>
        </form>
    </header>

    <!-- Контейнер для результатів пошуку -->
    <div id="search-results"></div>
</main>

<!-- Права панель профілю -->
<aside class="profile" role="complementary" aria-label="Профіль адміністратора">
    <div class="profile-box">
        <img src="/images/admin-icon.png" alt="Admin" class="profile-icon">
        <#if admin??>
            <h3>${admin.firstName} ${admin.lastName}</h3>
            <p>Логін: ${admin.username}</p>
            <p>Email: ${admin.email}</p>
            <p>Роль: ${admin.role}</p>
        <#else>
            <p>Інформація про адміністратора недоступна</p>
        </#if>
    </div>

    <!-- Повідомлення від клієнтів -->
    <section class="support-messages">
        <h4>Повідомлення від клієнтів</h4>
        <#if supportMessages?? && (supportMessages?size > 0)>
            <#list supportMessages as msg>
                <div class="support-msg">
                    <p><b>${msg.username} ${msg.lastName}</b>: ${msg.message}</p>
                    <#if !msg.resolved>
                        <form action="/admin/support/resolve/${msg.id}" method="post">
                            <button type="submit" class="btn-unblock-user">Виконано</button>
                        </form>
                    </#if>
                </div>
            </#list>
        <#else>
            <p>Немає нових повідомлень</p>
        </#if>
    </section>
</aside>

<!-- Футер -->
<footer class="footer" role="contentinfo">
    © 2026 Система платежів. Усі права захищені.
</footer>

<!-- Стилі для кнопок -->
<style>
    .btn-block-user {
        background-color: #e53935;
        color: #fff;
        border: none;
        padding: 6px 12px;
        border-radius: 4px;
        cursor: pointer;
        font-weight: bold;
    }
    .btn-block-user:hover { background-color: #c62828; }

    .btn-unblock-user, .btn-unblock-card {
        background-color: #43a047;
        color: #fff;
        border: none;
        padding: 6px 12px;
        border-radius: 4px;
        cursor: pointer;
        font-weight: bold;
    }
    .btn-unblock-user:hover, .btn-unblock-card:hover { background-color: #2e7d32; }

    .support-messages {
        margin-top: 20px;
        padding: 10px;
        background: #f5f5f5;
        border-radius: 6px;
    }
    .support-msg {
        margin-bottom: 10px;
        padding: 8px;
        background: #fff;
        border: 1px solid #ddd;
        border-radius: 4px;
    }
    .support-msg p {
        margin: 0 0 5px 0;
    }
</style>

</body>
</html>
