<!DOCTYPE html>
<html lang="uk">
<head>
    <meta charset="UTF-8">
    <title>Оплата товарів та послуг</title>
    <link rel="stylesheet" href="/css/forms.css">
</head>
<body>
<div id="paymentsGoodsModal" class="modal" aria-hidden="true">
    <div class="modal-content">
        <h2>Оплата товарів та послуг</h2>
        <div class="payment-container">

            <!-- Ліва панель: категорії -->
            <div class="categories">
                <h3>Виберіть постачальника послуг</h3>

                <!-- Зв’язок, Інтернет, телебачення -->
                <div class="category-group">
                    <p class="category-title">Зв’язок, Інтернет, телебачення</p>
                    <div class="category-list">
                        <div class="tile" data-store="Vodafone"><img src="/images/vodafone.png" alt="Vodafone"></div>
                        <div class="tile" data-store="Kyivstar"><img src="/images/kyivstar.png" alt="Kyivstar"></div>
                        <div class="tile" data-store="Lifecell"><img src="/images/lifecell.png" alt="Lifecell"></div>
                        <div class="tile" data-store="Volia"><img src="/images/volia.png" alt="Volia"></div>
                    </div>
                </div>

                <!-- Комунальні послуги -->
                <div class="category-group">
                    <p class="category-title">Комунальні послуги</p>
                    <div class="category-list">
                        <div class="tile" data-store="Kyivvodokanal"><img src="/images/kyivvodokanal.png" alt="Kyivvodokanal"></div>
                        <div class="tile" data-store="Naftogaz"><img src="/images/naftogaz.png" alt="Naftogaz"></div>
                        <div class="tile" data-store="Yasno"><img src="/images/yasno.png" alt="Yasno"></div>
                        <div class="tile" data-store="Kyivenergo"><img src="/images/kyivenergo.png" alt="Kyivenergo"></div>
                    </div>
                </div>

                <!-- Електроніка та техніка -->
                <div class="category-group">
                    <p class="category-title">Електроніка та техніка</p>
                    <div class="category-list">
                        <div class="tile" data-store="Rozetka"><img src="/images/rozetka.png" alt="Rozetka"></div>
                        <div class="tile" data-store="Allo"><img src="/images/allo.png" alt="Allo"></div>
                        <div class="tile" data-store="Foxtrot"><img src="/images/foxtrot.png" alt="Foxtrot"></div>
                        <div class="tile" data-store="Comfy"><img src="/images/comfy.png" alt="Comfy"></div>
                    </div>
                </div>

                <!-- повідомлення про помилку вибору постачальника -->
                <span id="store-error" class="error-message"></span>
            </div>

            <!-- Права панель: форма -->
            <div class="form-panel">
                <form id="service-payment-form">
                    <!-- приховане поле для вибраного магазину -->
                    <input type="hidden" id="selectedStore" name="serviceCategory">

                    <label for="card-select">Картка відправника</label>
                    <select id="card-select" name="cardId">
                        <#list cards as c>
                            <option
                                    value="${c.id}"
                                    data-balance="${c.balance?string['0.00']}"
                                    data-blocked="${c.blocked?string('true','false')}">

                                ${c.cardNumber} — ${c.balance?string['0.00']} грн
                            </option>
                        </#list>
                    </select>

                    <span id="card-error" class="error-message"></span>

                    <label>Ім’я та прізвище</label>
                    <input type="text" id="fullName" value="${user.firstName} ${user.lastName}" readonly>

                    <label>Телефон</label>
                    <input type="text" id="phone" value="${user.phoneNumber}" readonly>

                    <label for="accountNumber">Номер особового рахунку або замовлення</label>
                    <input type="text" id="accountNumber" name="accountNumber">
                    <span id="accountNumber-error" class="error-message"></span>

                    <label for="amount">Сума оплати</label>
                    <input type="number" id="amount" name="amount" step="0.01">
                    <span id="amount-error" class="error-message"></span>

                    <div class="fee-row" aria-live="polite">
                        <div>Комісія (1%): <span id="commissionModal">0.00</span> <span class="currency">грн</span></div>
                        <div>До списання: <span id="totalModal">0.00</span> <span class="currency">грн</span></div>
                    </div>

                    <!-- CVV поле (спочатку приховане) -->
                    <div id="cvv-field" style="display:none;">
                        <label for="cvv">CVV:</label>
                        <input type="text" id="cvv" name="cvv" maxlength="3">
                        <span id="cvv-error" class="error-message"></span>
                    </div>

                    <div class="button-row">
                        <button type="submit" class="btn-primary">Оплатити</button>
                        <button type="button" id="cancel-btn" class="cancel">Відмінити</button>
                    </div>
                </form>
            </div>
        </div>
    </div>
</div>
</div>
</body>
</html>
