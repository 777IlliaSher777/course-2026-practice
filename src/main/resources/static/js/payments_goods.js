// payments_goods.js
document.addEventListener("DOMContentLoaded", function() {
    const openBtn = document.getElementById("open-payments-goods");
    const modal = document.getElementById("paymentsGoodsModal");
    const cancelBtn = document.getElementById("cancel-btn");

    const tiles = document.querySelectorAll(".tile");
    const selectedStoreInput = document.getElementById("selectedStore");

    const accountNumberInput = document.getElementById("accountNumber");
    const amountInput = document.querySelector("#paymentsGoodsModal #amount");
    const commissionSpan = document.getElementById("commissionModal");
    const totalSpan = document.getElementById("totalModal");
    const form = document.getElementById("service-payment-form");
    const cvvField = document.getElementById("cvv-field");
    const cvvInput = document.getElementById("cvv");

    const toNumber = (v) => {
        if (v == null) return 0;
        const n = parseFloat(String(v).replace(',', '.').trim());
        return Number.isFinite(n) ? n : 0;
    };

    const round2 = (n) => Math.round((n + Number.EPSILON) * 100) / 100;

    function isSelectedCardBlocked() {

        const selectedCard =
            document.querySelector("#card-select option:checked");

        if (!selectedCard) return false;

        return selectedCard.dataset.blocked === "true";
    }

    function updateSubmitButton() {

        const submitBtn =
            document.querySelector('#service-payment-form button[type="submit"]');

        if (!submitBtn) return;

        if (isSelectedCardBlocked()) {

            submitBtn.disabled = true;

            document.getElementById("card-error").textContent =
                "Картка заблокована. Оплата недоступна.";

        } else {

            submitBtn.disabled = false;

            document.getElementById("card-error").textContent = "";
        }
    }

    function updateComputed() {
        const amount = toNumber(amountInput?.value || 0);
        const commission = round2(amount * 0.01);
        const total = round2(amount + commission);

        if (commissionSpan) commissionSpan.textContent = commission.toFixed(2);
        if (totalSpan) totalSpan.textContent = total.toFixed(2);

        console.log("updateComputed called:", amount, commission, total);

        const selectedCard = document.querySelector("#card-select option:checked");
        const balance = toNumber(selectedCard?.dataset.balance || 0);

        let ok = true;

        if (isSelectedCardBlocked()) {

            document.getElementById("amount-error").textContent =
                "Картка заблокована. Оплата недоступна.";

            ok = false;
        }

        if (amount <= 0) {
            document.getElementById("amount-error").textContent = "Введіть коректну суму (більше 0).";
            ok = false;
        } else if (total > balance) {
            document.getElementById("amount-error").textContent = "Недостатньо коштів для оплати з урахуванням комісії.";
            ok = false;
        } else {
            document.getElementById("amount-error").textContent = "";
        }
        return ok;
    }

    window.updateComputed = updateComputed;

    if (amountInput) {
        amountInput.addEventListener("input", updateComputed);
    }

    const cardSelect = document.getElementById("card-select");

    if (cardSelect) {
        cardSelect.addEventListener("change", updateSubmitButton);
    }

    if (openBtn && modal) {
        openBtn.addEventListener("click", () => {
            modal.setAttribute("aria-hidden", "false");
        });
    }

    if (cancelBtn && modal) {
        cancelBtn.addEventListener("click", () => {
            modal.setAttribute("aria-hidden", "true");
            form.reset();
            if (commissionSpan) commissionSpan.textContent = "0.00";
            if (totalSpan) totalSpan.textContent = "0.00";
            cvvField.style.display = "none";
            tiles.forEach(t => t.classList.remove("active"));
            document.querySelectorAll(".error-message").forEach(el => el.textContent = "");
        });
    }

    if (modal) {
        modal.addEventListener("click", (e) => {
            if (e.target === modal) {
                modal.setAttribute("aria-hidden", "true");
            }
        });
    }

    tiles.forEach(tile => {
        tile.addEventListener("click", () => {
            tiles.forEach(t => t.classList.remove("active"));
            tile.classList.add("active");
            selectedStoreInput.value = tile.dataset.store;

            if (["Rozetka","Allo","Foxtrot","Comfy"].includes(tile.dataset.store)) {
                cvvField.style.display = "block";
            } else {
                cvvField.style.display = "none";
                cvvInput.value = "";
            }
        });
    });

    // слухач submit з { once: true }
    form.addEventListener("submit", async (e) => {
        e.preventDefault();

        if (isSelectedCardBlocked()) {

            document.getElementById("card-error").textContent =
                "Картка заблокована. Оплата недоступна.";

            return;
        }

        document.querySelectorAll(".error-message").forEach(el => el.textContent = "");

        document.querySelectorAll(".error-message")
            .forEach(el => el.textContent = "");

        let valid = true;

        if (!selectedStoreInput.value) {
            const storeError = document.getElementById("store-error");
            if (storeError) {
                storeError.textContent = "Будь ласка, виберіть постачальника послуг";
            }
            valid = false;
        }

        if (!accountNumberInput.value.trim()) {
            document.getElementById("accountNumber-error").textContent = "Заповніть номер особового рахунку або замовлення";
            valid = false;
        }

        if (!updateComputed()) {
            valid = false;
        }

        if (cvvField.style.display === "block") {
            if (!cvvInput.value || !/^\d{3}$/.test(cvvInput.value)) {
                document.getElementById("cvv-error").textContent = "Введіть коректний CVV (3 цифри)";
                valid = false;
            } else {
                document.getElementById("cvv-error").textContent = "";
            }
        }

        if (valid) {
            try {
                const response = await fetch('/payments-goods/pay', {
                    method: 'POST',
                    body: new FormData(form)
                });

                if (response.ok) {

                    sessionStorage.setItem(
                        "successMessage",
                        "Оплату успішно виконано!"
                    );

                    modal.setAttribute("aria-hidden", "true");

                    window.location.href = "/client/home";
                } else {
                    const errorText = await response.text();
                    if (errorText.toLowerCase().includes("cvv")) {
                        document.getElementById("cvv-error").textContent = errorText;
                    } else if (errorText.toLowerCase().includes("сума") || errorText.toLowerCase().includes("коштів")) {
                        document.getElementById("amount-error").textContent = errorText;
                    } else if (errorText.toLowerCase().includes("рахунок")) {
                        document.getElementById("accountNumber-error").textContent = errorText;
                    } else {
                        alert("Помилка: " + errorText);
                    }
                }
            } catch (err) {
                alert("Сталася помилка при оплаті: " + err.message);
            }
        }
    }, { once: true }); // <--- ключове виправлення

    updateSubmitButton();

    const successClose = document.getElementById("success-close");
    if (successClose) {
        successClose.addEventListener("click", () => {
            document.getElementById("successModal").setAttribute("aria-hidden", "true");
            window.location.href = "/client/home";
        });
    }
});
