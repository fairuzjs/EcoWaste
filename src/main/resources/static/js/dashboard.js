(function () {
    function byId(id) {
        return document.getElementById(id);
    }

    function setValue(id, value) {
        var element = byId(id);
        if (element) {
            element.value = value || "";
        }
    }

    function setText(id, value) {
        var element = byId(id);
        if (element) {
            element.textContent = value;
        }
    }

    function focusFirstField(modal) {
        var firstField = modal ? modal.querySelector("form input:not([type='hidden']), form select, form textarea") : null;
        if (firstField) {
            window.setTimeout(function () {
                firstField.focus();
            }, 80);
        }
    }

    function openFormModal() {
        var modal = byId("formModal");
        if (!modal) {
            return;
        }
        modal.classList.add("show");
        modal.setAttribute("aria-hidden", "false");
        document.body.classList.add("modal-open");
        focusFirstField(modal);
    }

    window.closeFormModal = function () {
        var modal = byId("formModal");
        if (!modal) {
            return;
        }
        modal.classList.remove("show");
        modal.setAttribute("aria-hidden", "true");
        document.body.classList.remove("modal-open");
    };

    function markEditMode(formCardId, title, buttonText) {
        var formCard = byId(formCardId || "formCard");
        var indicator = byId("editIndicator");
        var submitButton = byId("btnSubmit");

        if (formCard) {
            formCard.classList.add("edit-form-highlight");
        }
        if (indicator) {
            indicator.style.display = "inline-flex";
        }
        if (submitButton) {
            submitButton.textContent = buttonText || "Simpan Perubahan";
            submitButton.className = "btn btn-warning";
        }
        setText("formTitle", title || "Mode Edit");

        if (formCard && window.innerWidth <= 1180) {
            formCard.scrollIntoView({ behavior: "smooth", block: "start" });
        }
        openFormModal();
    }

    function clearSelectedRows(tableId) {
        var table = byId(tableId);
        if (!table) {
            return;
        }
        table.querySelectorAll("tbody tr").forEach(function (row) {
            row.classList.remove("row-selected");
        });
    }

    function selectRow(tableId, rowId) {
        clearSelectedRows(tableId);
        var row = byId(rowId);
        if (row) {
            row.classList.add("row-selected");
        }
    }

    function resetEditState(defaultTitle, defaultButton) {
        var formCard = byId("formCard");
        var indicator = byId("editIndicator");
        var submitButton = byId("btnSubmit");

        if (formCard) {
            formCard.classList.remove("edit-form-highlight");
        }
        if (indicator) {
            indicator.style.display = "none";
        }
        if (submitButton) {
            submitButton.textContent = defaultButton || "Simpan";
            submitButton.className = "btn btn-primary";
        }
        setText("formTitle", defaultTitle || "Tambah Data");
    }

    window.toggleSidebar = function () {
        var sidebar = document.querySelector(".sidebar");
        var overlay = document.querySelector(".sidebar-overlay");
        if (sidebar) {
            sidebar.classList.toggle("open");
        }
        if (overlay) {
            overlay.classList.toggle("show");
        }
    };

    window.closeSidebar = function () {
        var sidebar = document.querySelector(".sidebar");
        var overlay = document.querySelector(".sidebar-overlay");
        if (sidebar) {
            sidebar.classList.remove("open");
        }
        if (overlay) {
            overlay.classList.remove("show");
        }
    };

    window.scrollToHashSection = function (event, sectionId) {
        var section = byId(sectionId);
        if (!section) {
            return true;
        }
        if (event) {
            event.preventDefault();
        }
        section.scrollIntoView({ behavior: "smooth", block: "start" });
        window.closeSidebar();
        if (window.history && window.history.replaceState) {
            window.history.replaceState(null, "", "#" + sectionId);
        }
        return false;
    };

    window.toggleDropdown = function (button) {
        if (button) {
            button.classList.toggle("open");
        }
    };

    window.filterTable = function (inputId, tableId, selectors) {
        var input = byId(inputId);
        var table = byId(tableId);
        var query = input ? input.value.toLowerCase() : "";
        var targets = (selectors || "").split(",").map(function (item) {
            return item.trim();
        }).filter(Boolean);

        if (!table || targets.length === 0) {
            return;
        }

        table.querySelectorAll("tbody tr").forEach(function (row) {
            var haystack = targets.map(function (selector) {
                var cell = row.querySelector(selector);
                return cell ? cell.textContent.toLowerCase() : "";
            }).join(" ");

            row.style.display = haystack.indexOf(query) >= 0 ? "" : "none";
        });
    };

    window.filterCards = function (inputId, containerId, cardSelector, selectors) {
        var input = byId(inputId);
        var container = byId(containerId);
        var query = input ? input.value.toLowerCase() : "";
        var targets = (selectors || "").split(",").map(function (item) {
            return item.trim();
        }).filter(Boolean);

        if (!container || targets.length === 0) {
            return;
        }

        container.querySelectorAll(cardSelector).forEach(function (card) {
            var haystack = targets.map(function (selector) {
                var element = card.querySelector(selector);
                return element ? element.textContent.toLowerCase() : "";
            }).join(" ");

            card.style.display = haystack.indexOf(query) >= 0 ? "" : "none";
        });
    };

    window.confirmDelete = function (message) {
        var event = window.event;
        if (event) {
            event.preventDefault();
        }
        
        var targetElement = event ? (event.currentTarget || event.target) : null;
        var targetAnchor = targetElement ? targetElement.closest('a') : null;
        var targetUrl = targetAnchor ? targetAnchor.getAttribute('href') : null;
        
        if(!targetUrl) return false;

        var modal = byId("confirmModal");
        if (!modal) {
            modal = document.createElement("div");
            modal.className = "modal-overlay";
            modal.id = "confirmModal";
            modal.setAttribute("aria-hidden", "true");
            modal.innerHTML = `
                <section class="modal-dialog card card-soft modal-dialog-sm" role="dialog" aria-modal="true" aria-labelledby="confirmTitle" style="max-width: 400px; text-align: center; padding: 24px;">
                    <div style="margin-bottom: 16px; color: var(--danger);">
                        <svg fill="none" stroke="currentColor" viewBox="0 0 24 24" aria-hidden="true" style="width: 48px; height: 48px; margin: 0 auto;">
                            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 9v2m0 4h.01m-6.938 4h13.856c1.54 0 2.502-1.667 1.732-3L13.732 4c-.77-1.333-2.694-1.333-3.464 0L3.34 16c-.77 1.333.192 3 1.732 3z"></path>
                        </svg>
                    </div>
                    <h2 id="confirmTitle" style="margin-bottom: 8px; font-size: 1.25rem;">Konfirmasi Hapus</h2>
                    <p id="confirmMessage" style="color: var(--text-muted); margin-bottom: 24px;">Apakah Anda yakin ingin menghapus data ini?</p>
                    <div class="form-actions" style="justify-content: center; gap: 12px; margin-top: 0;">
                        <button type="button" class="btn btn-outline" onclick="closeConfirmModal()">Batal</button>
                        <button type="button" id="confirmOkBtn" class="btn btn-danger">Ya, Hapus</button>
                    </div>
                </section>
            `;
            document.body.appendChild(modal);
        }

        setText("confirmMessage", message || "Apakah Anda yakin ingin menghapus data ini?");
        
        modal.classList.add("show");
        modal.setAttribute("aria-hidden", "false");
        document.body.classList.add("modal-open");

        var confirmBtn = byId("confirmOkBtn");
        var newBtn = confirmBtn.cloneNode(true);
        confirmBtn.parentNode.replaceChild(newBtn, confirmBtn);

        newBtn.addEventListener("click", function () {
            window.location.href = targetUrl;
        });

        return false;
    };

    window.closeConfirmModal = function () {
        var modal = byId("confirmModal");
        if (modal) {
            modal.classList.remove("show");
            modal.setAttribute("aria-hidden", "true");
            document.body.classList.remove("modal-open");
        }
    };

    window.openUserForm = function () {
        window.resetUserForm();
        openFormModal();
    };

    window.editUser = function (button) {
        var data = button.dataset;
        selectRow("wargaTable", "warga-row-" + data.id);
        setValue("idUser", data.id);
        setValue("nama", data.nama);
        setValue("username", data.username);
        setValue("password", "");
        setValue("alamat", data.alamat);
        setValue("noHp", data.noHp);
        setValue("role", data.role);
        markEditMode("formCard", "Edit Data Warga", "Simpan Perubahan");
    };

    window.resetUserForm = function () {
        ["idUser", "nama", "username", "password", "alamat", "noHp"].forEach(function (id) {
            setValue(id, "");
        });
        setValue("role", "WARGA");
        clearSelectedRows("wargaTable");
        resetEditState("Tambah Warga", "Simpan Warga");
    };

    window.openCategoryForm = function () {
        window.resetCategoryForm();
        openFormModal();
    };

    window.editCategory = function (button) {
        var data = button.dataset;
        selectRow("categoryTable", "cat-row-" + data.id);
        setValue("idCategory", data.id);
        setValue("namaKategori", data.nama);
        markEditMode("formCard", "Edit Kategori Sampah", "Simpan Perubahan");
    };

    window.resetCategoryForm = function () {
        setValue("idCategory", "");
        setValue("namaKategori", "");
        clearSelectedRows("categoryTable");
        resetEditState("Tambah Kategori Sampah", "Simpan Kategori");
    };

    window.openWasteForm = function () {
        window.resetWasteForm();
        openFormModal();
    };

    window.editWaste = function (button) {
        var data = button.dataset;
        selectRow("wasteTable", "waste-row-" + data.id);
        setValue("idWaste", data.id);
        setValue("namaSampah", data.nama);
        setValue("categoryId", data.categoryId);
        markEditMode("formCard", "Edit Jenis Sampah", "Simpan Perubahan");
    };

    window.resetWasteForm = function () {
        setValue("idWaste", "");
        setValue("namaSampah", "");
        setValue("categoryId", "");
        clearSelectedRows("wasteTable");
        resetEditState("Tambah Jenis Sampah", "Simpan Jenis Sampah");
    };

    window.openTransactionForm = function () {
        window.resetTransactionForm();
        openFormModal();
    };

    window.editTransaction = function (button) {
        var data = button.dataset;
        selectRow("trxTable", "trx-row-" + data.id);
        setValue("idTransaction", data.id);
        setValue("userId", data.userId);
        setValue("wasteId", data.wasteId);
        setValue("jumlahKg", data.jumlahKg);
        setValue("tanggal", data.tanggal);
        markEditMode("formCard", "Edit Transaksi Setoran", "Simpan Perubahan");
    };

    window.resetTransactionForm = function () {
        setValue("idTransaction", "");
        setValue("userId", "");
        setValue("wasteId", "");
        setValue("jumlahKg", "");
        var tanggal = byId("tanggal");
        if (tanggal) {
            tanggal.valueAsDate = new Date();
        }
        clearSelectedRows("trxTable");
        resetEditState("Tambah Transaksi Setoran", "Simpan Setoran");
    };

    document.addEventListener("DOMContentLoaded", function () {
        var tanggal = byId("tanggal");
        if (tanggal && !tanggal.value) {
            tanggal.valueAsDate = new Date();
        }

        var modal = byId("formModal");
        if (modal) {
            modal.addEventListener("click", function (event) {
                if (event.target === modal) {
                    window.closeFormModal();
                }
            });
        }
    });

    document.addEventListener("keydown", function (event) {
        if (event.key === "Escape") {
            window.closeFormModal();
        }
    });
})();
