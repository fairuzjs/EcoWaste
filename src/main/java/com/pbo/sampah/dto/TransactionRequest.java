package com.pbo.sampah.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import com.pbo.sampah.model.TransactionStatus;

public class TransactionRequest {

    @NotNull(message = "userId tidak boleh kosong")
    private Long userId;

    @NotNull(message = "wasteId tidak boleh kosong")
    private Long wasteId;

    @NotNull(message = "jumlahKg tidak boleh kosong")
    @Min(value = 1, message = "jumlahKg harus lebih dari 0")
    private Double jumlahKg;

    @NotNull(message = "tanggal tidak boleh kosong")
    private LocalDate tanggal;

    private TransactionStatus status;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getWasteId() {
        return wasteId;
    }

    public void setWasteId(Long wasteId) {
        this.wasteId = wasteId;
    }

    public Double getJumlahKg() {
        return jumlahKg;
    }

    public void setJumlahKg(Double jumlahKg) {
        this.jumlahKg = jumlahKg;
    }

    public LocalDate getTanggal() {
        return tanggal;
    }

    public void setTanggal(LocalDate tanggal) {
        this.tanggal = tanggal;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public void setStatus(TransactionStatus status) {
        this.status = status;
    }
}
