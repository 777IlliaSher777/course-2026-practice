// payments.js

function openTransferModal() {
    const modal = document.getElementById("transferModal");
    if (modal) modal.style.display = "block";
}

function closeTransferModal() {
    const modal = document.getElementById("transferModal");
    if (modal) modal.style.display = "none";
}

document.addEventListener("DOMContentLoaded", () => {
    const ownCardBtn = document.getElementById("ownCardBtn");
    const ownCardSelect = document.getElementById("ownCardSelect");
    const otherCardInput = document.getElementById("otherCardInput");
    const senderSelect = document.getElementById("senderCardId");
    const receiverSelect = document.getElementById("receiverCardId");
    const amountInput = document.getElementById("amount");
    const commissionSpan = document.getElementById("commission");
    const totalSpan = document.getElementById("total");
    const submitBtn = document.getElementById("submitTransfer");

    const amountError = document.getElementById("amountError");
    const receiverErrorOwn = document.getElementById("receiverErrorOwn");
    const receiverErrorOther = document.getElementById("receiverErrorOther");
    const senderError = document.getElementById("senderError");

    // Утиліти
    const toNumber = (v) => {
        const n = Number(String(v).replace(',', '.'));
        return Number.isFinite(n) ? n : 0;
    };
    const round2 = (n) => Math.round((n + Number.EPSILON) * 100) / 100;
    const calculateCommission = (amount) => amount > 0 ? round2(amount * 0.01 + 5.00) : 0;

    // Перевірка блокування картки
    function isSelectedCardBlocked() {

        if (!senderSelect) return false;

        const selectedOption =
            senderSelect.options[senderSelect.selectedIndex];

        if (!selectedOption) return false;

        return selectedOption.dataset.blocked === "true";
    }

    // Початково: показуємо поле іншої картки, селект прихований
    if (otherCardInput) otherCardInput.style.display = "block";
    if (ownCardSelect) ownCardSelect.style.display = "none";

    // Перемикач режиму
    if (ownCardBtn && ownCardSelect && otherCardInput) {
        ownCardBtn.addEventListener("click", () => {
            const showingOwn = ownCardSelect.style.display !== "none";
            if (showingOwn) {
                ownCardSelect.style.display = "none";
                otherCardInput.style.display = "block";
                ownCardBtn.setAttribute("aria-pressed", "false");
            } else {
                ownCardSelect.style.display = "block";
                otherCardInput.style.display = "none";
                ownCardBtn.setAttribute("aria-pressed", "true");
            }
            updateComputed();
        });
    }

    // Заборона вибору тієї ж картки
    const disableSameCard = () => {
        if (!senderSelect || !receiverSelect) return;
        const senderId = String(senderSelect.value || "");
        Array.from(receiverSelect.options).forEach(opt => {
            // не вимикаємо пустий варіант
            opt.disabled = (String(opt.value || "") === senderId && String(opt.value || "") !== "");
        });
        if (receiverSelect.value === senderId) {
            receiverSelect.value = "";
        }
    };

    if (senderSelect) senderSelect.addEventListener("change", () => { disableSameCard(); updateComputed(); });
    if (receiverSelect) receiverSelect.addEventListener("change", updateComputed);

    // Оновлення комісії та total + повідомлення
    function updateComputed() {
        if (amountError) amountError.textContent = "";
        if (senderError) senderError.textContent = "";
        if (receiverErrorOwn) receiverErrorOwn.textContent = "";
        if (receiverErrorOther) receiverErrorOther.textContent = "";

        const amount = toNumber(amountInput?.value || 0);
        const commission = calculateCommission(amount);
        const total = round2(amount + commission);

        if (commissionSpan) commissionSpan.textContent = commission.toFixed(2);
        if (totalSpan) totalSpan.textContent = total.toFixed(2);

        // Отримуємо баланс відправника (data-balance має бути числом у атрибуті)
        let senderBalance = 0;
        if (senderSelect) {
            const idx = senderSelect.selectedIndex;
            if (idx >= 0) {
                const opt = senderSelect.options[idx];
                if (opt) {
                    const balAttr = opt.getAttribute("data-balance");
                    // Підтримуємо формат з комою або крапкою
                    senderBalance = toNumber(balAttr);
                }
            }
        }

        let ok = true;

        // Якщо картка заблокована
        if (isSelectedCardBlocked()) {

            ok = false;

            if (senderError) {
                senderError.textContent =
                    "Картка заблокована. Перекази недоступні.";
            }
        }

        if (amount <= 0) {
            ok = false;
            if (amountError) amountError.textContent = "Введіть коректну суму (більше 0).";
        }
        if (total > senderBalance) {
            ok = false;
            if (amountError) amountError.textContent = "Недостатньо коштів для переказу з урахуванням комісії.";
        }

        const ownMode = ownCardSelect && ownCardSelect.style.display !== "none";
        if (ownMode) {
            if (!receiverSelect || !receiverSelect.value) {
                ok = false;
                if (receiverErrorOwn) receiverErrorOwn.textContent = "Оберіть картку отримувача зі списку.";
            }
            if (senderSelect && receiverSelect && senderSelect.value && receiverSelect.value && senderSelect.value === receiverSelect.value) {
                ok = false;
                if (receiverErrorOwn) receiverErrorOwn.textContent = "Неможливо переказати на ту саму картку.";
            }
        } else {
            const otherInputField = document.getElementById("receiverCardNumber");
            const val = otherInputField ? otherInputField.value.trim() : "";
            if (!val) {
                ok = false;
                if (receiverErrorOther) receiverErrorOther.textContent = "Введіть номер картки отримувача.";
            } else {
                const digits = val.replace(/\s+/g, '');
                if (!/^\d{16}$/.test(digits)) {
                    ok = false;
                    if (receiverErrorOther) receiverErrorOther.textContent = "Номер картки має містити рівно 16 цифр!";
                }
            }
        }

        if (submitBtn) submitBtn.disabled = !ok;
    }

    // Події для оновлення при вводі
    if (amountInput) amountInput.addEventListener("input", updateComputed);
    const receiverCardNumberInput = document.getElementById("receiverCardNumber");
    if (receiverCardNumberInput) receiverCardNumberInput.addEventListener("input", updateComputed);

    updateComputed();
    disableSameCard();

    // Валідація перед відправкою (дублює повідомлення для надійності)
    const transferForm = document.getElementById("transferForm");
    if (transferForm) {
        transferForm.addEventListener("submit", (e) => {
            updateComputed();
            if (submitBtn && submitBtn.disabled) {
                e.preventDefault(); // блокуємо відправку якщо є помилки
            } else {
                // Додаткова підготовка: видаляємо пробіли з номера картки перед відправкою
                if (receiverCardNumberInput && receiverCardNumberInput.value) {
                    receiverCardNumberInput.value = receiverCardNumberInput.value.replace(/\s+/g, '');
                }
            }
        });
    }
});
