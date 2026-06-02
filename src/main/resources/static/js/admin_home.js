document.addEventListener("DOMContentLoaded", () => {
    const form = document.querySelector(".search-form");
    const resultsDiv = document.getElementById("search-results");

    form.addEventListener("submit", async (e) => {
        e.preventDefault();
        const queryInput = form.querySelector("input[name='query']");
        const query = queryInput.value.trim();
        if (!query) return;

        try {
            const response = await fetch(`/admin/search?query=${encodeURIComponent(query)}`);
            if (response.ok) {
                const data = await response.json();
                // data тепер масив [{user, cards}, {user, cards}, ...]
                if (Array.isArray(data) && data.length > 0) {
                    resultsDiv.innerHTML = `
                        <section class="block">
                            <h2>Результати пошуку</h2>
                            <table class="styled-table">
                                <thead>
                                    <tr>
                                        <th>User ID</th>
                                        <th>Логін</th>
                                        <th>Прізвище</th>
                                        <th>Статус акаунта</th>
                                        <th>Дія</th>
                                        <th>Картки</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    ${data.map(item => `
                                        <tr data-user-id="${item.user.id}">
                                            <td>${item.user.id}</td>
                                            <td>${item.user.username}</td>
                                            <td>${item.user.lastName}</td>
                                            <td class="user-status">${item.user.blocked ? "Blocked" : "Active"}</td>
                                            <td class="user-actions">
                                                ${item.user.blocked
                        ? `<button class="btn-unblock-user" onclick="unblockUser(${item.user.id})">Розблокувати акаунт</button>`
                        : `<button class="btn-block-user" onclick="blockUser(${item.user.id})">Заблокувати акаунт</button>`}
                                            </td>
                                            <td>
                                                ${item.cards.length > 0
                        ? `<table class="styled-table">
                                <thead>
                                    <tr>
                                        <th>Номер картки</th>
                                        <th>Статус</th>
                                        <th>Дія</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    ${item.cards.map(c => `
                                        <tr data-card-id="${c.id}">
                                            <td>${c.cardNumber}</td>
                                            <td><span class="card-status">${c.blocked ? "Blocked" : "Active"}</span></td>
                                            <td class="card-actions">
                                                ${c.blocked
                            ? `<button class="btn-unblock-card" onclick="unblockCard(${c.id})">Розблокувати картку</button>`
                            : ""}
                                            </td>
                                        </tr>
                                    `).join("")}
                                </tbody>
                            </table>`
                        : "Немає карток"}
                                            </td>
                                        </tr>
                                    `).join("")}
                                </tbody>
                            </table>
                        </section>
                    `;
                } else {
                    resultsDiv.textContent = "Користувача не знайдено";
                }
            } else {
                resultsDiv.textContent = "Помилка пошуку";
            }
        } catch (err) {
            resultsDiv.textContent = "Помилка: " + err.message;
        }
    });
});

// --- Дії адміністратора ---
async function blockUser(userId) {
    try {
        const response = await fetch(`/admin/block/${userId}`, { method: "POST" });
        if (response.ok) {
            const row = document.querySelector(`tr[data-user-id="${userId}"]`);
            row.querySelector(".user-status").textContent = "Blocked";
            row.querySelector(".user-actions").innerHTML =
                `<button class="btn-unblock-user" onclick="unblockUser(${userId})">Розблокувати акаунт</button>`;
        }
    } catch (err) {
        console.error("Помилка при блокуванні акаунта:", err);
    }
}

async function unblockUser(userId) {
    try {
        const response = await fetch(`/admin/unblock/${userId}`, { method: "POST" });
        if (response.ok) {
            const row = document.querySelector(`tr[data-user-id="${userId}"]`);
            row.querySelector(".user-status").textContent = "Active";
            row.querySelector(".user-actions").innerHTML =
                `<button class="btn-block-user" onclick="blockUser(${userId})">Заблокувати акаунт</button>`;
        }
    } catch (err) {
        console.error("Помилка при розблокуванні акаунта:", err);
    }
}

async function unblockCard(cardId) {
    try {
        const response = await fetch(`/admin/unblock-card/${cardId}`, { method: "POST" });
        if (response.ok) {
            const row = document.querySelector(`tr[data-card-id="${cardId}"]`);
            if (row) {
                row.querySelector(".card-status").textContent = "Active";
                row.querySelector(".card-actions").innerHTML = ""; // очищаємо блок дій
            }
        }
    } catch (err) {
        console.error("Помилка при розблокуванні картки:", err);
    }
}
