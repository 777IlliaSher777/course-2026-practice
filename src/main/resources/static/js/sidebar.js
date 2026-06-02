document.addEventListener("DOMContentLoaded", () => {
    // Переказ з картки на картку
    const sidebarTransfer = document.getElementById("sidebar-transfer");
    if (sidebarTransfer) {
        sidebarTransfer.addEventListener("click", (e) => {
            e.preventDefault();
            openTransferModal(); // відкриє #transferModal
        });
    }

    // Переказ на IBAN
    const sidebarIban = document.getElementById("sidebar-iban");
    if (sidebarIban) {
        sidebarIban.addEventListener("click", (e) => {
            e.preventDefault();
            document.getElementById("open-iban-modal")?.click();
        });
    }

    // Оплата товарів та послуг
    const sidebarGoods = document.getElementById("sidebar-goods");
    if (sidebarGoods) {
        sidebarGoods.addEventListener("click", (e) => {
            e.preventDefault();
            document.getElementById("open-payments-goods")?.click();
        });
    }
});