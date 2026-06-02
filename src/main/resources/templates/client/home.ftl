<!DOCTYPE html>
<html lang="uk">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Домашня сторінка</title>
    <link rel="stylesheet" href="/css/home.css">
    <link rel="stylesheet" href="/css/forms.css"> <!-- стилі для форм -->
    <script src="/js/datetime.js" defer></script>
    <script src="/js/cards.js" defer></script>
    <script src="/js/support.js" defer></script>
    <script src="/js/sidebar.js" defer></script>
    <script src="/js/payments.js" defer></script>
    <script src="/js/SuccessMessage.js" defer></script>
    <script src="/js/transactions.js" defer></script>
    <script src="/js/iban-transfer.js" defer></script>
    <script src="/js/payments_goods.js" defer></script>
</head>
<body>

<!-- Модальне вікно створення картки -->
<#include "createCardForm.ftl">

<!-- Модальне вікно переказу -->
<#include "transferForm.ftl">

<!-- Модальне вікно переказу на IBAN -->
<#include "ibantransfer.ftl">

<!-- Модальне вікно оплати товарів та послуг -->
<#include "payments_goods.ftl">

<!-- Модальне вікно підтримки -->
<#include "supportForm.ftl">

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
        <h1>Ласкаво просимо, ${user.firstName!''}!</h1>
        <p id="datetime" aria-live="polite"></p>
    </header>

    <!-- Горизонтальна стрічка карток -->
    <section class="cards-wrapper" id="cardsContainer" aria-label="Картки">
        <div class="card add-card" onclick="openCreateCardModal()" role="button" tabindex="0" aria-label="Додати картку">
            <span class="plus">+</span>
            <p>Додати картку</p>
        </div>

        <#list cards as card>
            <div class="card" style="background-image: url('/images/${card.type?html}.png')" aria-label="Картка">
                <p class="card-number">${card.cardNumber?html}</p>
                <p class="expiry">${card.expiry?html}</p>
                <p class="balance">
                    <span class="amount">${card.balance?string["0.00"]}</span>
                    <span class="currency">${card.currency!"UAH"}</span>
                </p>
            </div>
        </#list>
    </section>

    <!-- Кнопки дій -->
    <section class="actions" aria-label="Дії">
        <button class="btn-primary" onclick="openTransferModal()" type="button">Переказ з картки на картку</button>
        <button id="open-iban-modal" class="btn-primary" type="button" aria-controls="ibanTransferModal">Переказ на IBAN</button>
        <button id="open-payments-goods" class="btn-primary" type="button" aria-controls="paymentsGoodsModal">Оплата товарів та послуг</button>
    </section>

    <!-- Історія транзакцій -->
    <section class="transactions" aria-label="Історія транзакцій">
        <h2>Історія транзакцій</h2>
        <ul class="transactions-list">
            <#list transactions as transaction>
                <li class="transaction-row">
                    <div class="type ${transaction.type?lower_case}">${transaction.type}</div>
                    <div class="content-col
                    <#if transaction.context?contains("IBAN")>iban
                    <#elseif transaction.context?contains("товарів")>goods</#if>">
                        <#if transaction.context?? && (transaction.context?trim != "")>
                            (${transaction.context})
                        <#else>
                            &nbsp;
                        </#if>
                    </div>
                    <div class="date">${transaction.timestamp}</div>
                    <div class="amount
                        <#if transaction.type == "НАДХОДЖЕННЯ"> green
                        <#elseif transaction.type == "ОПЛАТА"> orange
                        <#else> black</#if>">
                        ${transaction.amount?string["0.00"]} UAH
                    </div>
                </li>
            </#list>
        </ul>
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

<div id="successOperationModal" class="success-modal">
    <div class="success-modal-content">

        <div class="success-modal-icon">
            ✓
        </div>

        <h2>Операція виконана успішно</h2>

        <p id="successModalText">
            Переказ виконано успішно
        </p>

        <button class="success-modal-btn"
                onclick="closeSuccessModal()">
            OK
        </button>

    </div>
</div>

<!-- Футер -->
<footer class="footer" role="contentinfo">
    © 2026 СИСТЕМА ПЛАТЕЖІВ. Усі права захищені.
</footer>
</body>
</html>

<#if successMessage??>
    <script>
        document.addEventListener("DOMContentLoaded", () => {
            showSuccessModal("${successMessage}");
        });
    </script>
</#if>

<script>
    document.addEventListener("DOMContentLoaded", () => {

        const storageMessage =
            sessionStorage.getItem("successMessage");

        if (storageMessage) {

            showSuccessModal(storageMessage);

            sessionStorage.removeItem("successMessage");
        }

    });
</script>

