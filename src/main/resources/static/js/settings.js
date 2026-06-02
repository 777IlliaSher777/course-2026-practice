document.addEventListener("DOMContentLoaded", () => {
    // Вибір аватарки
    document.querySelectorAll(".avatar-choice").forEach(img => {
        img.addEventListener("click", () => {
            document.querySelectorAll(".avatar-choice").forEach(i => i.classList.remove("selected"));
            img.classList.add("selected");
            document.getElementById("profile-icon").src = img.src;
        });
    });

    // Перемикання теми
    document.getElementById("theme-light").addEventListener("click", () => {
        document.body.classList.remove("dark-theme");
        document.body.classList.add("light-theme");
        localStorage.setItem("theme", "light-theme");
    });

    document.getElementById("theme-dark").addEventListener("click", () => {
        document.body.classList.remove("light-theme");
        document.body.classList.add("dark-theme");
        localStorage.setItem("theme", "dark-theme");
    });

    // Збереження налаштувань
    document.getElementById("saveSettings").addEventListener("click", () => {
        const selectedAvatar = document.querySelector(".avatar-choice.selected")?.dataset.value;
        const theme = document.body.classList.contains("dark-theme") ? "dark" : "light";

        fetch("/api/settings", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ avatar: selectedAvatar, theme })
        }).then(res => {
            if (res.ok) alert("Налаштування збережено!");
            else alert("Помилка при збереженні.");
        });
    });
});
