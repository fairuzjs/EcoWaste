package com.pbo.sampah.dto;

public class CategoryReportResponse {
    private String namaKategori;
    private Double totalSampahKg;

    public CategoryReportResponse(String namaKategori, Double totalSampahKg) {
        this.namaKategori = namaKategori;
        this.totalSampahKg = totalSampahKg != null ? totalSampahKg : 0.0;
    }

    public String getNamaKategori() {
        return namaKategori;
    }

    public void setNamaKategori(String namaKategori) {
        this.namaKategori = namaKategori;
    }

    public Double getTotalSampahKg() {
        return totalSampahKg;
    }

    public void setTotalSampahKg(Double totalSampahKg) {
        this.totalSampahKg = totalSampahKg;
    }
}
