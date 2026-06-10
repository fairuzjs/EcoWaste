package com.pbo.sampah.dto;

import com.pbo.sampah.model.WasteTransaction;
import java.util.List;

public class UserReportResponse {
    private Long idUser;
    private String nama;
    private Long totalTransaksi;
    private Double totalSampahKg;
    private List<WasteTransaction> daftarTransaksi;

    public UserReportResponse(Long idUser, String nama, Long totalTransaksi, Double totalSampahKg, List<WasteTransaction> daftarTransaksi) {
        this.idUser = idUser;
        this.nama = nama;
        this.totalTransaksi = totalTransaksi;
        this.totalSampahKg = totalSampahKg != null ? totalSampahKg : 0.0;
        this.daftarTransaksi = daftarTransaksi;
    }

    public Long getIdUser() {
        return idUser;
    }

    public void setIdUser(Long idUser) {
        this.idUser = idUser;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public Long getTotalTransaksi() {
        return totalTransaksi;
    }

    public void setTotalTransaksi(Long totalTransaksi) {
        this.totalTransaksi = totalTransaksi;
    }

    public Double getTotalSampahKg() {
        return totalSampahKg;
    }

    public void setTotalSampahKg(Double totalSampahKg) {
        this.totalSampahKg = totalSampahKg;
    }

    public List<WasteTransaction> getDaftarTransaksi() {
        return daftarTransaksi;
    }

    public void setDaftarTransaksi(List<WasteTransaction> daftarTransaksi) {
        this.daftarTransaksi = daftarTransaksi;
    }
}
