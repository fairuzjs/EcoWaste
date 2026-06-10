package com.pbo.sampah.dto;

public class TotalReportResponse {
    private Long totalTransaksi;
    private Double totalSampahKg;
    private Long totalWarga;
    private Long totalJenisSampah;

    public TotalReportResponse(Long totalTransaksi, Double totalSampahKg, Long totalWarga, Long totalJenisSampah) {
        this.totalTransaksi = totalTransaksi;
        this.totalSampahKg = totalSampahKg != null ? totalSampahKg : 0.0;
        this.totalWarga = totalWarga;
        this.totalJenisSampah = totalJenisSampah;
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

    public Long getTotalWarga() {
        return totalWarga;
    }

    public void setTotalWarga(Long totalWarga) {
        this.totalWarga = totalWarga;
    }

    public Long getTotalJenisSampah() {
        return totalJenisSampah;
    }

    public void setTotalJenisSampah(Long totalJenisSampah) {
        this.totalJenisSampah = totalJenisSampah;
    }
}
