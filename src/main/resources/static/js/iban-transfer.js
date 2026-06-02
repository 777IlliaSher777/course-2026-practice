// src/main/resources/static/js/iban-transfer.js
(function () {
    'use strict';

    const FEE_RATE = 0.015;
    const PURPOSE_MAX = 420;
    const IBAN_LENGTH = 29;
    const IBAN_PREFIX = 'UA';

    const openBtn = document.getElementById('open-iban-modal');
    const modal = document.getElementById('iban-modal');
    const backdrop = document.getElementById('iban-backdrop');
    const cancelBtn = document.getElementById('btn-cancel-iban');
    const form = document.getElementById('iban-form');

    const fromCardSelect = document.getElementById('from-card-select');
    const ibanInput = document.getElementById('iban-input');
    const recipientInput = document.getElementById('recipient-name-input');
    const idnInput = document.getElementById('idn-input');
    const amountInput = document.getElementById('amount-input');
    const feeValue = document.getElementById('fee-value');
    const totalValue = document.getElementById('total-value');
    const purposeInput = document.getElementById('purpose-input');
    const purposeCount = document.getElementById('purpose-count');
    const submitBtn = document.getElementById('btn-submit-iban');
    const transactionsList = document.getElementById('transactions-list');

    const fromCardError = document.getElementById('from-card-error');
    const ibanError = document.getElementById('iban-error');
    const recipientError = document.getElementById('recipient-error');
    const idnError = document.getElementById('idn-error');
    const ibanAmountError = document.getElementById("iban-amount-error");
    const purposeError = document.getElementById('purpose-error');
    const formError = document.getElementById('iban-form-error');

    function openModal() {
        if (!modal) return;
        modal.setAttribute('aria-hidden', 'false');
        document.body.style.overflow = 'hidden';
        setTimeout(() => { if (ibanInput) ibanInput.focus(); }, 120);
    }
    function closeModal() {
        if (!modal) return;
        modal.setAttribute('aria-hidden', 'true');
        document.body.style.overflow = '';
        if (form) form.reset();
        updateFee();
        if (purposeCount) purposeCount.textContent = '0';
        [fromCardError, ibanError, recipientError, idnError, ibanAmountError, purposeError, formError]
            .forEach(el => { if (el) el.textContent = ''; });
        enableSubmit();
    }

    if (openBtn) openBtn.addEventListener('click', e => { e.preventDefault(); openModal(); });
    if (cancelBtn) cancelBtn.addEventListener('click', e => { e.preventDefault(); closeModal(); });
    if (backdrop) backdrop.addEventListener('click', e => { e.preventDefault(); closeModal(); });
    document.addEventListener('keydown', e => { if (e.key === 'Escape') closeModal(); });

    function validateIBANStrict(iban) {
        if (!iban) return false;
        const cleaned = iban.replace(/\s+/g, '').toUpperCase();
        return cleaned.length === IBAN_LENGTH &&
            cleaned.startsWith(IBAN_PREFIX) &&
            /^[A-Z]{2}[0-9A-Z]{27}$/.test(cleaned);
    }

    function formatAmount(n) { return Number.isFinite(n) ? n.toFixed(2) : '0.00'; }

    function updateFee() {
        if (!amountInput || !feeValue || !totalValue) return;
        const amount = parseFloat(amountInput.value) || 0;
        const fee = Math.round((amount * FEE_RATE) * 100) / 100;
        const total = Math.round((amount + fee) * 100) / 100;
        feeValue.textContent = formatAmount(fee);
        totalValue.textContent = formatAmount(total);
    }

    if (purposeInput) {
        purposeInput.addEventListener('input', () => {
            const len = purposeInput.value.length;
            if (purposeCount) purposeCount.textContent = String(len);
            if (purposeCount) purposeCount.style.color = (len > PURPOSE_MAX) ? '#b00020' : '';
        });
    }

    function disableSubmit() { if (submitBtn) { submitBtn.disabled = true; submitBtn.classList.add('disabled'); } }
    function enableSubmit() { if (submitBtn) { submitBtn.disabled = false; submitBtn.classList.remove('disabled'); } }

    function getSelectedCardBalance() {
        if (!fromCardSelect) return 0;
        const opt = fromCardSelect.options[fromCardSelect.selectedIndex];
        if (!opt) return 0;
        const bal = opt.getAttribute('data-balance');
        return bal ? parseFloat(bal) : 0;
    }

    function isSelectedCardBlocked() {
        if (!fromCardSelect) return false;

        const opt = fromCardSelect.options[fromCardSelect.selectedIndex];

        if (!opt) return false;

        return opt.dataset.blocked === 'true';

        if (fromCardSelect) {
            fromCardSelect.addEventListener("change", updateSubmitButton);
        }
    }

    if (amountInput) {
        amountInput.addEventListener('input', () => {
            const amount = parseFloat(amountInput.value) || 0;
            updateFee();
            const fee = parseFloat(feeValue.textContent) || 0;
            const selectedBalance = getSelectedCardBalance() || 0;

            if (amount <= 0) {
                ibanAmountError.textContent = 'Введіть коректну суму (більше 0).';
                disableSubmit();
            } else if ((amount + fee) > selectedBalance) {
                ibanAmountError.textContent = 'Недостатньо коштів для переказу з урахуванням комісії.';
                disableSubmit();
            } else {
                ibanAmountError.textContent = '';
                enableSubmit();
            }
        });
    }

    // Автопідставлення даних за IBAN
    if (ibanInput) {
        ibanInput.addEventListener('blur', async () => {
            const iban = ibanInput.value.trim().toUpperCase();
            if (!validateIBANStrict(iban)) return;
            try {
                const response = await fetch(`/api/iban-transfers/lookup/${iban}`);
                if (response.ok) {
                    const data = await response.json();
                    if (data.recipientName && recipientInput) {
                        recipientInput.value = data.recipientName;
                    }
                    if (data.recipientIdn && idnInput) {
                        idnInput.value = data.recipientIdn;
                    }
                }
            } catch (err) {
                console.error("IBAN lookup error", err);
            }
        });
    }

    if (form) {
        form.addEventListener('submit', async function (e) {
            e.preventDefault();
            [fromCardError, ibanError, recipientError, idnError, ibanAmountError, purposeError, formError]
                .forEach(el => { if (el) el.textContent = ''; });

            const fromCardId = fromCardSelect ? parseInt(fromCardSelect.value, 10) || null : null;
            const iban = (ibanInput?.value || '').replace(/\s+/g, '').toUpperCase().replace(/[^0-9A-Z]/g, '').slice(0, IBAN_LENGTH);
            if (ibanInput) ibanInput.value = iban;
            const recipientName = recipientInput?.value.trim() || '';
            const recipientIdn = idnInput?.value.trim() || '';
            const amount = parseFloat(amountInput?.value) || 0;
            const fee = parseFloat(feeValue?.textContent) || 0;
            const total = parseFloat(totalValue?.textContent) || 0;
            const purpose = purposeInput?.value.trim() || '';

            if (!fromCardId) { fromCardError.textContent = 'Оберіть картку відправника.'; return; }

            if (isSelectedCardBlocked()) {
                fromCardError.textContent =
                    'Картка заблокована. IBAN переказ недоступний.';
                return;
            }

            if (!validateIBANStrict(iban)) { ibanError.textContent = `IBAN має починатися з '${IBAN_PREFIX}' і містити рівно ${IBAN_LENGTH} символів.`; return; }
            if (!recipientIdn) { idnError.textContent = 'Вкажіть ІПН або ЄДРПОУ отримувача.'; return; }
            if (!recipientName) { recipientError.textContent = 'Вкажіть ПІБ отримувача або назва компанії.'; return; }
            if (amount <= 0) { ibanAmountError.textContent = 'Введіть коректну суму (більше 0).'; return; }
            if (!purpose) { purposeError.textContent = 'Вкажіть призначення платежу.'; return; }

            updateFee();
            const selectedBalance = getSelectedCardBalance() || 0;
            if ((amount + fee) > selectedBalance) { ibanAmountError.textContent = 'Недостатньо коштів для переказу з урахуванням комісії.'; return; }

            disableSubmit();

            try {
                const response = await fetch('/api/iban-transfers', {
                    method: 'POST',
                    headers: { 'Content-Type': 'application/json' },
                    body: JSON.stringify({
                        fromCardId,
                        iban,
                        recipientName,
                        recipientIdn,
                        amount,
                        fee,
                        total,
                        purpose
                    })
                });

                if (!response.ok) {
                    const errorText = await response.text();
                    formError.textContent = errorText || 'Помилка при переказі.';
                    enableSubmit();
                    return;
                }

                const saved = await response.json();
                if (transactionsList) {
                    const li = document.createElement('li');
                    li.textContent = `Переказ на ${saved.iban} — ${saved.amount} грн`;
                    transactionsList.prepend(li);
                }

                closeModal();

                sessionStorage.setItem(
                    "successMessage",
                    "IBAN-переказ виконано успішно!"
                );

                window.location.href = "/client/home"; // оновлюємо домашню сторінку після успіху
            } catch (err) {
                formError.textContent = 'Помилка з’єднання з сервером.';
                enableSubmit();
            }

            updateSubmitButton();
        });
    }
})();
