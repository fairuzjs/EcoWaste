package com.pbo.sampah.model;

import jakarta.persistence.*;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idUser;

    @Column(nullable = false)
    private String nama;

    @Column(nullable = false)
    private String alamat;

    private String noHp;

    @Column(unique = true, length = 50)
    private String username;

    private String password;

    @Column(nullable = false)
    private boolean enabled = true;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    @JsonIgnore
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<WasteTransaction> transactions;

    // Constructors
    public User() {
    }

    public User(String nama, String alamat, String noHp, Role role, String username, String password) {
        this.nama = nama;
        this.alamat = alamat;
        this.noHp = noHp;
        this.role = role;
        this.username = username;
        this.password = password;
        this.enabled = true;
    }

    public User(String nama, String alamat, String noHp, Role role) {
        this.nama = nama;
        this.alamat = alamat;
        this.noHp = noHp;
        this.role = role;
        this.username = "user_" + System.currentTimeMillis(); // Default unique username
        this.password = "$2a$10$w8f8TjP7kH/z1tO/h0GgQOXjMh5M.9Qv5a.p4L.m/W02Zq/Y5p2kG"; // "warga123" encrypted as default
        this.enabled = true;
    }

    // Getters and Setters (Encapsulation)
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

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public String getNoHp() {
        return noHp;
    }

    public void setNoHp(String noHp) {
        this.noHp = noHp;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public List<WasteTransaction> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<WasteTransaction> transactions) {
        this.transactions = transactions;
    }
}
