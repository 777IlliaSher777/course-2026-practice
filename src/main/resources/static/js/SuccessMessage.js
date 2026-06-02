function showSuccessModal(message) {

    document.getElementById("successModalText").textContent =
        message;

    document.getElementById("successOperationModal")
        .style.display = "flex";
}

function closeSuccessModal() {

    document.getElementById("successOperationModal")
        .style.display = "none";
}

