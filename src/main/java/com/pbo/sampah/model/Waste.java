package com.pbo.sampah.model;

import jakarta.persistence.*;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "wastes")
public class Waste {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idWaste;

    @Column(nullable = false)
    private String namaSampah;

    @ManyToOne
    @JoinColumn(name = "id_category", nullable = false)
    private WasteCategory category;

    @JsonIgnore
    @OneToMany(mappedBy = "waste", cascade = CascadeType.ALL)
    private List<WasteTransaction> transactions;

    public Waste() {
    }

    public Waste(String namaSampah, WasteCategory category) {
        this.namaSampah = namaSampah;
        this.category = category;
    }

    public Long getIdWaste() {
        return idWaste;
    }

    public void setIdWaste(Long idWaste) {
        this.idWaste = idWaste;
    }

    public String getNamaSampah() {
        return namaSampah;
    }

    public void setNamaSampah(String namaSampah) {
        this.namaSampah = namaSampah;
    }

    public WasteCategory getCategory() {
        return category;
    }

    public void setCategory(WasteCategory category) {
        this.category = category;
    }

    public List<WasteTransaction> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<WasteTransaction> transactions) {
        this.transactions = transactions;
    }
}
