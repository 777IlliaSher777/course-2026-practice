// cards.js
document.addEventListener("DOMContentLoaded", function() {
    const form = document.getElementById("createCardForm");
    const container = document.getElementById("cardsContainer");
    const modal = document.getElementById("createCardModal");

    // Відкрити модальне вікно
    window.openCreateCardModal = function() {
        modal.style.display = "block";
    };

    // Закрити модальне вікно
    window.closeCreateCardModal = function() {
        modal.style.display = "none";
    };

    // Маскування номера картки
    function maskCardNumber(number) {
        if (!number) return "";
        const digits = number.replace(/\s+/g, "");
        return digits.replace(/^(\d{4})(\d{4})(\d{4})(\d{4})$/, "$1 **** **** $4");
    }

    // Маскуємо всі номери карток на сторінці
    document.querySelectorAll(".card-number").forEach(el => {
        el.textContent = maskCardNumber(el.textContent.trim());
    });

    // Обробка створення картки
    form.addEventListener("submit", function(event) {
        event.preventDefault();

        const cardType = document.getElementById("cardType").value;
        const cardNumber = document.getElementById("cardNumber").value.trim();
        const iban = document.getElementById("iban").value.trim();
        const expiry = document.getElementById("expiry").value;
        const currency = document.getElementById("currency").value;

        const cardNumberError = document.getElementById("cardNumberError");
        const ibanError = document.getElementById("ibanError");
        const expiryError = document.getElementById("expiryError");

        let hasError = false;

        // Валідація номера картки (16 цифр)
        if (!/^\d{16}$/.test(cardNumber)) {
            cardNumberError.textContent = "Номер картки має містити рівно 16 цифр!";
            hasError = true;
        } else {
            cardNumberError.textContent = "";
        }

        // Валідація IBAN
        if (!/^UA[0-9A-Z]{27}$/.test(iban)) {
            ibanError.textContent = "IBAN має містити рівно 29 символів і починатися з 'UA'!";
            hasError = true;
        } else {
            ibanError.textContent = "";
        }

        // Валідація терміну дії
        if (!expiry) {
            expiryError.textContent = "Будь ласка, виберіть термін дії картки!";
            hasError = true;
        } else {
            expiryError.textContent = "";
        }

        if (hasError) return;

        fetch("/client/cards/create", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({
                cardType,
                cardNumber,
                iban,
                expiry,
                currency
            })
        })
            .then(response => {
                if (!response.ok) {
                    throw new Error("Помилка створення картки");
                }
                return response.json();
            })
            .then(card => {
                const cardDiv = document.createElement("div");
                cardDiv.classList.add("card");
                cardDiv.style.backgroundImage = `url('/images/${card.type}.png')`;

                cardDiv.innerHTML = `
                <p class="card-number">${maskCardNumber(card.cardNumber)}</p>
                <p class="expiry">${card.expiry}</p>
                <p class="balance"><span class="amount">${card.balance}</span> <span class="currency">${card.currency}</span></p>
            `;

                const addCardBlock = document.querySelector(".add-card");
                if (addCardBlock) {
                    container.insertBefore(cardDiv, addCardBlock);
                } else {
                    container.insertBefore(cardDiv, container.firstChild);
                }

                // закриваємо модальне вікно
                closeCreateCardModal();
                form.reset();

                // якщо треба редірект — залишаємо
                window.location.href = "/client/home";
            })
            .catch(err => console.error("Card creation error:", err));
    });

    // Горизонтальний скрол колесиком
    const cardsWrapper = document.querySelector(".cards-wrapper");
    if (cardsWrapper) {
        cardsWrapper.addEventListener("wheel", function(event) {
            event.preventDefault();
            cardsWrapper.scrollLeft += event.deltaY;
        });
    }
});
