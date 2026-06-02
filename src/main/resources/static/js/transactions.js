// transactions.js

// Замінюємо T на пробіл у датах
function formatTransactionDates() {
    document.querySelectorAll(".transactions .date").forEach(function(el) {
        if (el.textContent.includes("T")) {
            el.textContent = el.textContent.replace("T", " ");
        }
    });
}

// Фарбування типів транзакцій
function colorTransactionTypes() {
    document.querySelectorAll(".transactions .type").forEach(function(el) {
        const text = el.textContent.trim();
        if (text === "НАДХОДЖЕННЯ") {
            el.style.color = "green";
            el.style.fontWeight = "bold";
        } else if (text === "СПИСАННЯ") {
            el.style.color = "black";
            el.style.fontWeight = "bold";
        } else if (text === "ОПЛАТА") {
            el.style.color = "orange";
            el.style.fontWeight = "bold";
        }
    });
}

// Запускаємо після завантаження сторінки
document.addEventListener("DOMContentLoaded", function() {
    formatTransactionDates();
    colorTransactionTypes();
});
