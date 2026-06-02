document.addEventListener("DOMContentLoaded", () => {
    const modal = document.getElementById("supportModal");
    const supportLink = document.getElementById("supportLink");
    const cancelBtn = document.getElementById("cancelBtn"); // кнопка "Відмінити"

    if (supportLink) {
        supportLink.addEventListener("click", (e) => {
            e.preventDefault(); // блокує перехід по href="#"
            modal.style.display = "block";
        });
    }

    if (cancelBtn) {
        cancelBtn.addEventListener("click", () => {
            modal.style.display = "none";
        });
    }

    window.addEventListener("click", (event) => {
        if (event.target === modal) {
            modal.style.display = "none";
        }
    });
});
