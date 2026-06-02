let selectedCardId = null;

// Відкрити модальне вікно
function openBlockModal(cardId) {
    selectedCardId = cardId;
    document.getElementById("blockModal").style.display = "block";
}

// Закрити модальне вікно
function closeBlockModal() {
    document.getElementById("blockModal").style.display = "none";
    selectedCardId = null;
}

document.addEventListener("DOMContentLoaded", () => {
    const confirmBtn = document.getElementById("confirmBlockBtn");

    confirmBtn.addEventListener("click", async () => {
        if (!selectedCardId) return;

        try {
            const response = await fetch(`/client/cards/block/${selectedCardId}`, {
                method: "POST"
            });

            if (response.ok) {
                // Знаходимо рядок таблиці по cardId
                const row = document.querySelector(`tr[data-card-id="${selectedCardId}"]`);
                if (row) {
                    // Оновлюємо статус
                    row.querySelector(".card-status").textContent = "Заблокована";
                    // Замінюємо кнопку на текст
                    row.querySelector(".card-actions").innerHTML = `<span class="text-muted">Недоступно</span>`;
                }
            } else {
                console.error("Помилка при блокуванні картки");
            }
        } catch (err) {
            console.error("Помилка:", err);
        } finally {
            closeBlockModal();
        }
    });
});
