<!DOCTYPE html>
<html lang="uk">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Мої картки</title>
    <script src="/js/support.js" defer></script>
    <script src="/js/sidebar.js" defer></script>
    <script src="/js/datetime.js" defer></script>
    <script src="/js/client_cards.js" defer></script>
    <link rel="stylesheet" href="/css/home.css">
    <link rel="stylesheet" href="/css/client_cards.css">
</head>
<body>

<!-- Ліва панель -->
<aside class="sidebar" role="navigation" aria-label="Головне меню">
    <h2>СИСТЕМА ПЛАТЕЖІВ</h2>
    <ul>
        <li><a href="/client/home">Головна</a></li>
        <li><a href="/client/cards">Мої картки</a></li>
        <li><a href="#" id="sidebar-transfer">Переказ з картки на картку</a></li>
        <li><a href="#" id="sidebar-iban">Переказ на IBAN</a></li>
        <li><a href="#" id="sidebar-goods">Оплата товарів та послуг</a></li>
        <li><a href="#" id="supportLink">Підтримка</a></li>
        <li><a href="/auth/logout">Вийти</a></li>
    </ul>
</aside>

<!-- Основна частина -->
<main class="main-content" role="main">
    <header class="header">
        <h1>Мої картки</h1>
        <p id="datetime" aria-live="polite"></p>
    </header>

    <!-- Таблиця карток -->
    <section class="cards-table" aria-label="Перелік карток">
        <table class="styled-table">
            <thead>
            <tr>
                <th>Номер картки</th>
                <th>Тип</th>
                <th>Баланс</th>
                <th>Статус</th>
                <th>Дія</th>
            </tr>
            </thead>
            <tbody>
            <#if cards?? && (cards?size > 0)>
                <#list cards as card>
                    <tr data-card-id="${card.id}">
                        <td>${card.cardNumber?html}</td>
                        <td>${card.type?html}</td>
                        <td>${card.balance?string["0.00"]} ${card.currency!"UAH"}</td>
                        <td><span class="card-status"><#if card.blocked>Заблокована<#else>Активна</#if></span></td>
                        <td class="card-actions">
                            <#if !card.blocked>
                                <button class="btn-block-card" onclick="openBlockModal(${card.id})">Заблокувати</button>
                            <#else>
                                <span class="text-muted">Недоступно</span>
                            </#if>
                        </td>
                    </tr>
                </#list>
            <#else>
                <tr><td colspan="5">Немає карток</td></tr>
            </#if>
            </tbody>
        </table>
    </section>
</main>

<!-- Права панель профілю -->
<aside class="profile" role="complementary" aria-label="Профіль користувача">
    <div class="profile-box">
        <img src="/images/user-icon.png" alt="User" class="profile-icon">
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

<!-- Модальне вікно блокування картки -->
<div id="blockModal" class="modal">
    <div class="modal-content">
        <span class="close" onclick="closeBlockModal()">&times;</span>
        <h3>Блокування картки</h3>
        <p>Ви впевнені, що хочете заблокувати цю картку?</p>
        <button id="confirmBlockBtn" class="btn-block-card">Підтвердити</button>
    </div>
</div>

</body>
</html>
