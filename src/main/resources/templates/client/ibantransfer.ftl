<!-- resources/templates/client/ibantransfer.ftl -->
<div id="iban-modal" class="modal" aria-hidden="true" data-user-id="${user.id!''}">
    <div class="modal-backdrop" id="iban-backdrop"></div>

    <div class="modal-content" role="dialog" aria-labelledby="iban-title" aria-modal="true">
        <header class="modal-header">
            <h2 id="iban-title">Переказ на IBAN</h2>
        </header>

        <form id="iban-form" class="iban-form" novalidate>
            <input type="hidden" id="from-card-id-hidden" name="fromCardId" />

            <!-- Вибір картки -->
            <label for="from-card-select" class="label-title">Картка відправника</label>
                <select id="from-card-select" name="fromCardId" required>
                    <#if cards?exists && (cards?size > 0)>
                        <#list cards as c>
                            <option
                                    value="${c.id}"
                                    data-balance="${c.balance?string['0.00']}"
                                    data-blocked="${c.blocked?string('true','false')}">

                                ${c.cardNumber} — ${c.balance?string['0.00']} грн
                            </option>
                        </#list>
                    <#else>
                        <option value="">Виберіть картку</option>
                    </#if>
                </select>
                <div id="from-card-error" class="error-message"></div>
            </label>

            <!-- IBAN -->
            <label for="iban-input" class="label-title">Номер рахунку IBAN</label>
                <input id="iban-input" name="iban" type="text" placeholder="UAxxxxxxxxxxxxxxxxxxxxxxxxxxx" required />
                <div id="iban-error" class="error-message" aria-live="polite"></div>
            </label>

            <!-- ІПН -->
            <label for="idn-input" class="label-title">ІПН або ЄДРПОУ отримувача</label>
                <input id="idn-input" name="recipientIdn" type="text" required />
                <div id="idn-error" class="error-message"></div>
            </label>

            <!-- ПІБ -->
            <label for="recipient-name-input" class="label-title">ПІБ отримувача або назва компанії</label>
                <input id="recipient-name-input" name="recipientName" type="text" required />
                <div id="recipient-error" class="error-message"></div>
            </label>

            <!-- Сума -->
            <label for="amount-input" class="label-title">Сума переказу</label>
                <input id="amount-input" name="amount" type="number" step="0.01" min="0.01" required />
                <div id="iban-amount-error" class="error-message"></div>
            </label>

            <!-- Комісія -->
            <div class="fee-row" aria-live="polite">
                <div>Комісія (1.5%): <span id="fee-value">0.00</span> <span class="currency">грн</span></div>
                <div>До списання: <span id="total-value">0.00</span> <span class="currency">грн</span></div>
            </div>

            <!-- Призначення -->
            <label for="purpose-input" class="label-title">Призначення платежу</label>
                <textarea id="purpose-input" name="purpose" maxlength="420" rows="3"></textarea>
                <div class="char-counter"><span id="purpose-count">0</span>/420</div>
                <div id="purpose-error" class="error-message"></div>
            </label>

            <!-- Кнопки -->
            <div class="button-row">
                <button type="submit" class="btn-primary" id="btn-submit-iban">Переказати</button>
                <button type="button" class="cancel" id="btn-cancel-iban">Відмінити</button>
            </div>

            <!-- Загальна помилка форми -->
            <div id="iban-form-error" class="form-error" aria-live="polite"></div>
        </form>
    </div>
</div>
