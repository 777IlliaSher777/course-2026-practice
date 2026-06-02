function updateDateTime() {
    const now = new Date();
    const days = ["неділя", "понеділок", "вівторок", "середа", "четвер", "п’ятниця", "субота"];
    const dayName = days[now.getDay()];

    const options = {
        year: 'numeric',
        month: 'long',
        day: 'numeric',
        hour: '2-digit',
        minute: '2-digit',
        second: '2-digit'
    };

    document.getElementById("datetime").textContent =
        dayName.charAt(0).toUpperCase() + dayName.slice(1) + ", " +
        now.toLocaleDateString("uk-UA", options);
}

setInterval(updateDateTime, 1000);
window.onload = updateDateTime;
