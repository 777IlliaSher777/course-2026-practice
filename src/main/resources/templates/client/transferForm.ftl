<div id="transferModal" class="modal" role="dialog" aria-modal="true" aria-labelledby="transferModalTitle">
    <div class="modal-content">
        <h2 id="transferModalTitle">Переказ з картки на картку</h2>

        <form id="transferForm"
              method="post"
              action="${springMacroRequestContext.contextPath}/payments/transfer"
              novalidate>
            <#-- CSRF токен -->
            <#if _csrf??>
                <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}" />
            </#if>

            <input type="hidden" name="context" id="paymentContext" value="Переказ з картки на картку" />

            <!-- Картка відправника -->
            <label for="senderCardId"><strong>Картка відправника</strong></label>
            <select name="senderCardId" id="senderCardId" required aria-describedby="senderError">
                <#list cards as card>
                    <option
                            value="${card.id}"
                            data-balance="${card.balance?string['0.00']}"
                            data-number="${card.cardNumber}"
                            data-blocked="${card.blocked?string('true','false')}">

                        ${card.cardNumber} — ${card.balance?string['0.00']} грн
                    </option>
                </#list>
            </select>
            <span id="senderError" class="error-message"></span>

            <!-- Кнопка перемикання режиму -->
            <button type="button" id="ownCardBtn" aria-pressed="false">
                Поповнити свою карту
            </button>

            <!-- Вибір власної картки -->
            <div id="ownCardSelect" style="display:none;">
                <label for="receiverCardId"><strong>Картка отримувача (своя)</strong></label>
                <select name="receiverCardId" id="receiverCardId" aria-describedby="receiverErrorOwn">
                    <option value="">-- оберіть картку --</option>
                    <#list cards as card>
                        <option value="${card.id}" data-number="${card.cardNumber}">
                            ${card.cardNumber} — ${card.balance?string['0.00']} грн
                        </option>
                    </#list>
                </select>
                <span id="receiverErrorOwn" class="error-message"></span>
            </div>

            <!-- Номер іншої картки -->
            <div id="otherCardInput">
                <label for="receiverCardNumber"><strong>Картка отримувача</strong></label>
                <input
                        type="text"
                        name="receiverCardNumber"
                        id="receiverCardNumber"
                        maxlength="19"
                        pattern="[\d\s]{16,19}"
                        inputmode="numeric"
                        placeholder="1234 **** **** 5678"
                        aria-describedby="receiverErrorOther"
                        required
                />
                <span id="receiverErrorOther" class="error-message"></span>
            </div>

            <!-- Сума переказу -->
            <label for="amount"><strong>Сума переказу</strong></label>
            <input
                    type="number"
                    name="amount"
                    id="amount"
                    step="0.01"
                    min="0.01"
                    required
                    aria-describedby="amountError"
            />
            <span id="amountError" class="error-message"></span>

            <!-- Комісія -->
            <div class="commission-box">
                <p>Комісія 1% від суми + 5.00 UAH: <strong><span id="commission">0.00</span> грн</strong></p>
                <p>Буде знято з картки: <strong><span id="total">0.00</span> грн</strong></p>
            </div>

            <!-- Кнопки -->
            <div class="button-row">
                <button type="submit" id="submitTransfer" class="btn-primary" disabled>Переказати</button>
                <button type="button" class="cancel" onclick="closeTransferModal()">Відмінити</button>
            </div>
        </form>
    </div>
</div>
