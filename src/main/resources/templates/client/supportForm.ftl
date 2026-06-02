<div id="supportModal" class="modal" aria-hidden="true">
    <div class="modal-content">
        <h2>Звернення до адміністратора</h2>
        <form id="supportForm" action="/client/support/send" method="post">

            <label for="type">Тип запиту:</label>
            <select id="type" name="type" required>
                <option value="UNBLOCK_CARD">Розблокування картки</option>
                <option value="UNBLOCK_ACCOUNT">Розблокування акаунта</option>
                <option value="OTHER">Інше</option>
            </select>

            <label for="message">Повідомлення:</label>
            <textarea id="message" name="message" rows="4" placeholder="Опишіть проблему..."></textarea>

            <div class="button-row">
                <button type="submit" class="btn-primary">Відправити</button>
                <button type="button" class="cancel" id="cancelBtn">Відмінити</button>
            </div>
        </form>
    </div>
</div>

<script>
    document.addEventListener("DOMContentLoaded", () => {
        const modal = document.getElementById("supportModal");
        const supportLink = document.getElementById("supportLink");
        const cancelBtn = document.getElementById("cancelBtn");

        const closeModal = () => modal.setAttribute("aria-hidden", "true");

        if (supportLink) {
            supportLink.addEventListener("click", (e) => {
                e.preventDefault();
                modal.setAttribute("aria-hidden", "false");
            });
        }

        if (cancelBtn) cancelBtn.addEventListener("click", closeModal);

        window.addEventListener("click", (event) => {
            if (event.target === modal) {
                closeModal();
            }
        });
    });
</script>
