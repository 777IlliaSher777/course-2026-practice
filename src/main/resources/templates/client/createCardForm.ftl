<div id="createCardModal" class="modal" role="dialog" aria-modal="true" aria-labelledby="createCardTitle">
    <div class="modal-content">
        <h2 id="createCardTitle">Створення картки</h2>
        <form id="createCardForm" method="post" action="/client/cards/create" novalidate>
            <#-- CSRF токен -->
            <#if _csrf??>
                <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}" />
            </#if>

            <!-- Тип картки та валюта -->
            <label><strong>Тип картки та валюта:</strong></label>
            <div class="form-row flex">
                <select id="cardType" name="type" required>
                    <option value="VISA">Visa</option>
                    <option value="MASTERCARD">MasterCard</option>
                </select>
                <select id="currency" name="currency" required>
                    <option value="UAH" selected>UAH (гривня)</option>
                    <option value="USD">USD (долар)</option>
                    <option value="EUR">EUR (євро)</option>
                    <option value="GBP">GBP (фунт стерлінгів)</option>
                    <option value="CNY">CNY (юань)</option>
                </select>
            </div>

            <!-- Номер картки -->
            <label for="cardNumber"><strong>Номер картки:</strong></label>
            <input type="text" id="cardNumber" name="cardNumber" maxlength="16" required aria-describedby="cardNumberError">
            <span id="cardNumberError" class="error-message"></span>

            <!-- IBAN -->
            <label for="iban"><strong>IBAN:</strong></label>
            <input type="text" id="iban" name="iban" maxlength="29" required aria-describedby="ibanError">
            <span id="ibanError" class="error-message"></span>

            <!-- Термін дії -->
            <label for="expiry"><strong>Термін дії:</strong></label>
            <input type="month" id="expiry" name="expiry" required aria-describedby="expiryError">
            <span id="expiryError" class="error-message"></span>

            <!-- Кнопки -->
            <div class="button-row">
                <button type="submit" class="btn-primary">Зберегти</button>
                <button type="button" class="cancel" onclick="closeCreateCardModal()">Відмінити</button>
            </div>
        </form>
    </div>
</div>
