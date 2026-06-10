package com.pbo.sampah.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "waste_transactions")
public class WasteTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idTransaction;

    @ManyToOne
    @JoinColumn(name = "id_user", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "id_waste", nullable = false)
    private Waste waste;

    @Column(nullable = false)
    private Double jumlahKg;

    @Column(nullable = false)
    private LocalDate tanggal;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private TransactionStatus status;

    public WasteTransaction() {
    }

    public WasteTransaction(User user, Waste waste, Double jumlahKg, LocalDate tanggal, TransactionStatus status) {
        this.user = user;
        this.waste = waste;
        this.jumlahKg = jumlahKg;
        this.tanggal = tanggal;
        this.status = status;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public void setStatus(TransactionStatus status) {
        this.status = status;
    }

    public Long getIdTransaction() {
        return idTransaction;
    }

    public void setIdTransaction(Long idTransaction) {
        this.idTransaction = idTransaction;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Waste getWaste() {
        return waste;
    }

    public void setWaste(Waste waste) {
        this.waste = waste;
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
}
