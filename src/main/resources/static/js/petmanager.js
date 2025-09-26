document.addEventListener("DOMContentLoaded", function () {
    const sidebar = document.getElementById("sidebar");
    const mainContent = document.getElementById("mainContent");
    const toggleSidebar = document.getElementById("toggleSidebar");
    const sidebarTexts = document.querySelectorAll(".sidebar-text");
    toggleSidebar.addEventListener("click", function () {
        sidebar.classList.toggle("collapsed");
        if (sidebar.classList.contains("collapsed")) {
            mainContent.style.marginLeft = "80px";
            sidebarTexts.forEach((text) => {
                text.style.display = "none";
            });
            toggleSidebar.innerHTML =
                '<i class="ri-menu-unfold-line ri-lg"></i>';
        } else {
            mainContent.style.marginLeft = "260px";
            sidebarTexts.forEach((text) => {
                text.style.display = "block";
            });
            toggleSidebar.innerHTML = '<i class="ri-menu-fold-line ri-lg"></i>';
        }
    });
});

<!-- Chuyển dạng xem -->
document.addEventListener("DOMContentLoaded", function () {
    const gridViewBtn = document.getElementById("gridViewBtn");
    const tableViewBtn = document.getElementById("tableViewBtn");
    const gridView = document.getElementById("gridView");
    const tableView = document.getElementById("tableView");
    gridViewBtn.addEventListener("click", function () {
        gridView.classList.remove("hidden");
        tableView.classList.add("hidden");
        gridViewBtn.classList.add("active");
        tableViewBtn.classList.remove("active");
        tableViewBtn.classList.add("text-gray-500");
    });
    tableViewBtn.addEventListener("click", function () {
        gridView.classList.add("hidden");
        tableView.classList.remove("hidden");
        tableViewBtn.classList.add("active");
        gridViewBtn.classList.remove("active");
        gridViewBtn.classList.add("text-gray-500");
    });
});

<!-- Xổ menu -->
document.addEventListener("DOMContentLoaded", function () {
    // Pet Type Dropdown
    const petTypeDropdownToggle = document.querySelector(
        '[class*="flex items-center px-4 py-2 rounded-lg border"]'
    );
    const petTypeDropdown = document.getElementById("petTypeDropdown");
    if (petTypeDropdownToggle && petTypeDropdown) {
        petTypeDropdownToggle.addEventListener("click", function () {
            petTypeDropdown.classList.toggle("hidden");
            breedDropdown.classList.add("hidden");
            statusDropdown.classList.add("hidden");
        });
    }
    // Breed Dropdown
    const breedDropdownToggle = document.querySelectorAll(
        '[class*="flex items-center px-4 py-2 rounded-lg border"]'
    )[1];
    const breedDropdown = document.getElementById("breedDropdown");
    if (breedDropdownToggle && breedDropdown) {
        breedDropdownToggle.addEventListener("click", function () {
            breedDropdown.classList.toggle("hidden");
            petTypeDropdown.classList.add("hidden");
            statusDropdown.classList.add("hidden");
        });
    }
    // Status Dropdown
    const statusDropdownToggle = document.querySelectorAll(
        '[class*="flex items-center px-4 py-2 rounded-lg border"]'
    )[2];
    const statusDropdown = document.getElementById("statusDropdown");
    if (statusDropdownToggle && statusDropdown) {
        statusDropdownToggle.addEventListener("click", function () {
            statusDropdown.classList.toggle("hidden");
            petTypeDropdown.classList.add("hidden");
            breedDropdown.classList.add("hidden");
        });
    }
    // Close dropdowns when clicking outside
    document.addEventListener("click", function (event) {
        if (
            !event.target.closest(
                '[class*="flex items-center px-4 py-2 rounded-lg border"]'
            ) &&
            !event.target.closest("#petTypeDropdown") &&
            !event.target.closest("#breedDropdown") &&
            !event.target.closest("#statusDropdown")
        ) {
            petTypeDropdown.classList.add("hidden");
            statusDropdown.classList.add("hidden");
        }
    });
    // Handle checkbox clicks in dropdowns
    const checkboxes = document.querySelectorAll(".custom-checkbox");
    checkboxes.forEach((checkbox) => {
        checkbox.addEventListener("click", function () {
            const value = this.dataset.value;
            const dropdownId = this.closest('div[id$="Dropdown"]').id;
            const dropdownToggle = document.querySelector(
                `[class*="flex items-center px-4 py-2 rounded-lg border"]:has(+ #${dropdownId})`
            );
            // Uncheck all checkboxes in the same dropdown
            const dropdownCheckboxes = document.querySelectorAll(
                `#${dropdownId} .custom-checkbox`
            );
            dropdownCheckboxes.forEach((cb) => {
                cb.classList.remove("checked");
            });
            // Check the clicked checkbox
            this.classList.add("checked");
            // Close the dropdown
            document.getElementById(dropdownId).classList.add("hidden");
        });
    });
});

<!-- Thêm xóa -->
document.addEventListener("DOMContentLoaded", function () {
    // Elements for Add Pet Modal
    const addPetBtn = document.getElementById("addPetBtn");
    const addPetModal = document.getElementById("addPetModal");
    const closeAddPetModal = document.getElementById("closeAddPetModal");
    const cancelAddPet = document.getElementById("cancelAddPet");

    // Elements for Delete Confirmation Modal
    const deleteConfirmModal = document.getElementById("deleteConfirmModal");
    const closeDeleteModal = document.getElementById("closeDeleteModal");
    const cancelDelete = document.getElementById("cancelDelete");
    const confirmDelete = document.getElementById("confirmDelete");
    const deleteForm = document.getElementById("deleteForm");

    let petIdToDelete = null;

    // Open modal
    function openModal(modal) {
        if (!modal) return;
        const modalContent = modal.querySelector(".modal-content");
        if (!modalContent) return;
        modal.classList.remove("hidden");
        setTimeout(() => {
            modalContent.style.transform = "scale(1)";
            modalContent.style.opacity = "1";
        }, 10);
    }

    // Close modal
    function closeModal(modal) {
        if (!modal) return;
        const modalContent = modal.querySelector(".modal-content");
        if (!modalContent) return;
        modalContent.style.transform = "scale(0.95)";
        modalContent.style.opacity = "0";
        setTimeout(() => {
            modal.classList.add("hidden");
        }, 300);
    }

    // ================= ADD PET MODAL ================
    if (addPetBtn && addPetModal && closeAddPetModal && cancelAddPet) {
        addPetBtn.addEventListener("click", () => openModal(addPetModal));
        closeAddPetModal.addEventListener("click", () => closeModal(addPetModal));
        cancelAddPet.addEventListener("click", () => closeModal(addPetModal));
    }

    // Click outside to close
    if (addPetModal) {
        addPetModal.addEventListener("click", function (e) {
            if (e.target === addPetModal) {
                closeModal(addPetModal);
            }
        });
    }

    // ================= EDIT PET ================
    const editButtons = document.querySelectorAll(".btnEdit");

    editButtons.forEach(button => {
        button.addEventListener("click", function () {
            const petId = this.getAttribute("data-id");
            if (petId) {
                // Chuyển hướng sang trang edit
                window.location.href = `edit/${petId}`;
            }
        });
    });

    // ================= DELETE MODAL =================
    document.querySelectorAll(".btnDelete").forEach((btn) => {
        const parent = btn.closest("[data-id]");
        if (parent) {
            parent.addEventListener("click", function () {
                petIdToDelete = this.getAttribute("data-id");

                if (deleteForm && petIdToDelete) {
                    deleteForm.action = `/pets/admin/delete/${petIdToDelete}`;
                    openModal(deleteConfirmModal);
                }
            });
        }
    });

    // Close delete modal
    if (closeDeleteModal) {
        closeDeleteModal.addEventListener("click", () => closeModal(deleteConfirmModal));
    }

    if (cancelDelete) {
        cancelDelete.addEventListener("click", () => closeModal(deleteConfirmModal));
    }

    // Submit delete form
    if (confirmDelete) {
        confirmDelete.addEventListener("click", () => {
            if (deleteForm) deleteForm.submit();
        });
    }

    // Click outside to close
    if (deleteConfirmModal) {
        deleteConfirmModal.addEventListener("click", function (e) {
            if (e.target === deleteConfirmModal) {
                closeModal(deleteConfirmModal);
            }
        });
    }
});

document.addEventListener("DOMContentLoaded", function () {
    // Custom Radio Buttons
    const radioButtons = document.querySelectorAll(".custom-radio");
    radioButtons.forEach((radio) => {
        radio.addEventListener("click", function () {
            // Uncheck all radios in the same group
            const name = this.dataset.value;
            const group = document.querySelectorAll(
                `.custom-radio[data-value]`
            );
            group.forEach((btn) => {
                btn.classList.remove("checked");
            });
            // Check the clicked radio
            this.classList.add("checked");
        });
    });
    // Custom Switch
    const statusSwitch = document.getElementById("statusSwitch");
    if (statusSwitch) {
        statusSwitch.classList.add("active"); // Default to active
        statusSwitch.addEventListener("click", function () {
            this.classList.toggle("active");
        });
    }
});
