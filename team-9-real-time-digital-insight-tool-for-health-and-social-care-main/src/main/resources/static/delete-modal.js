document.addEventListener("DOMContentLoaded", () => {
    const deleteButtons = document.querySelectorAll(".btn-danger[data-user-id]");
    const modal = document.getElementById("deleteConfirmationModal");
    const cancelButton = document.getElementById("cancelButton");
    const confirmDeleteButton = document.getElementById("confirmDeleteButton");
    const deleteForm = document.getElementById("deleteForm");
    const deleteUserIdInput = document.getElementById("deleteUserId");

    // Show modal when delete button is clicked
    deleteButtons.forEach(button => {
        button.addEventListener("click", (event) => {
            event.preventDefault();
            const userId = button.getAttribute("data-user-id");
            deleteUserIdInput.value = userId; // Set the user ID in the hidden input
            modal.style.display = "flex"; // Show modal
        });
    });

    // Handle modal delete button click
    confirmDeleteButton.addEventListener("click", () => {
        deleteForm.submit(); // Submit the form
    });

    cancelButton.addEventListener("click", () => {
        modal.style.display = "none";
    });

    // Close modal when clicking outside of modal content
    window.addEventListener("click", (event) => {
        if (event.target === modal) {
            modal.style.display = "none";
        }
    });
});
