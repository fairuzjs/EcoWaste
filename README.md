# EcoWaste - Sistem Pencatatan, Monitoring, dan Pelaporan Setoran Sampah Warga

EcoWaste adalah sebuah aplikasi berbasis web yang dibangun dengan **Spring Boot** dan **Thymeleaf** untuk membantu mengelola, mencatat, dan memonitoring setoran sampah warga. Aplikasi ini memiliki dua peran utama (Role): **ADMIN** dan **WARGA**, yang masing-masing memiliki hak akses dan *dashboard* sendiri yang terpisah.

Aplikasi ini dibuat sebagai solusi digital untuk bank sampah tingkat warga, memudahkan proses pelaporan dan transparansi rekapitulasi sampah yang telah dikumpulkan.

---

## 📸 Cuplikan Layar (Screenshots)

*(Tambahkan/ubah *path* gambar di bawah ini dengan gambar aplikasi Anda yang sebenarnya)*

### Dashboard Admin
Admin memiliki akses penuh terhadap pengelolaan data warga, kategori, jenis sampah, serta memonitor riwayat setoran keseluruhan.

| Ringkasan & Grafik | Pengelolaan Warga/Kategori |
| :---: | :---: |
| ![Admin Dashboard 1](docs/images/admin_dashboard_1.jpg)<br>*Tampilan utama dashboard admin* | ![Admin Dashboard 2](docs/images/admin_dashboard_2.jpg)<br>*Halaman manajemen warga/kategori* |

### Dashboard Warga
Warga dapat memantau kontribusi sampah mereka dan dapat secara mandiri membuat formulir setoran.

| Ringkasan Personal Warga | Riwayat Setoran Saya |
| :---: | :---: |
| ![Warga Dashboard 1](docs/images/warga_dashboard_1.jpg)<br>*Tampilan ringkasan kontribusi lingkungan warga* | ![Warga Dashboard 2](docs/images/warga_dashboard_2.jpg)<br>*Halaman riwayat transaksi setoran mandiri* |

---

## ✨ Fitur Utama

### 🛡️ Fitur Admin (Pengelola)
* **Manajemen Warga**: Menambah, mengedit, dan menghapus data warga (sistem tidak menyediakan form *register* publik, semua warga dikelola oleh Admin).
* **Manajemen Kategori & Jenis Sampah**: Mengelola Master Data sampah yang dapat diterima.
* **Manajemen Transaksi Setoran**: 
  * Membuat pencatatan transaksi warga secara manual.
  * Menerima (Approve) atau Menolak (Reject) setoran mandiri yang dibuat oleh Warga melalui sistem.
* **Laporan / Pelaporan**: 
  * Ringkasan statistik (Total warga, total kategori, total kg sampah, dll).
  * Cetak Laporan (Total per kategori, Laporan detail per warga).

### 👥 Fitur Warga
* **Dashboard Personal**: Tampilan ramah pengguna untuk melihat total kontribusi sampah (dalam Kilogram) dan total frekuensi transaksi.
* **Setoran Mandiri**: Warga dapat membuat laporan setoran sampahnya sendiri ke sistem (status: *Menunggu/Pending*).
* **Riwayat Setoran**: Memonitoring seluruh riwayat setoran mandiri dan melihat apakah setorannya telah Disetujui/Ditolak oleh Admin.

---

## 💻 Teknologi yang Digunakan

* **Backend**: Java, Spring Boot, Spring Data JPA, Spring Security, Hibernate.
* **Frontend**: Thymeleaf, HTML5, Vanilla CSS, Vanilla JavaScript.
* **Database**: MySQL / MariaDB (Dijalankan menggunakan Laragon / XAMPP).
* **Build Tool**: Maven.
* **Lainnya**: BCryptPasswordEncoder (untuk keamanan *password*).

---

## 🚀 Panduan Instalasi (Setup & Run)

### Prasyarat System:
- **Java JDK**: Versi 17 atau ke atas (Telah diuji dengan JDK 21).
- **Maven**: (Atau Anda bisa menggunakan `mvnw` bawaan Spring).
- **Laragon / XAMPP**: Untuk menjalankan layanan MySQL Database lokal.

### Langkah-langkah:

1. **Jalankan Database Lokal**
   - Buka **Laragon** atau **XAMPP**.
   - Jalankan (*Start*) layanan **MySQL**.
   - Buat sebuah database baru dengan nama `db_setoran_sampah`. Anda bisa menggunakan HeidiSQL atau phpMyAdmin.

2. **Kloning Repositori / Ekstrak Project**
   - Buka folder proyek ini di IDE Anda (IntelliJ IDEA, VS Code, atau Eclipse).

3. **Konfigurasi Database**
   - Buka file `src/main/resources/application.properties`.
   - Pastikan konfigurasi URL, username, dan password sudah sesuai dengan MySQL lokal Anda:
     ```properties
     spring.datasource.url=jdbc:mysql://127.0.0.1:3306/db_setoran_sampah
     spring.datasource.username=root
     spring.datasource.password=
     ```

4. **Jalankan Aplikasi**
   - Anda dapat menjalankan proyek ini melalui IDE, atau melalui terminal menggunakan maven wrapper:
     ```bash
     .\mvnw spring-boot:run
     ```
   - Aplikasi akan *auto-generate* tabel database saat dijalankan pertama kali. Sistem *Seeder* akan otomatis membuatkan 1 Akun Admin dan 2 Akun Warga secara *default*.

5. **Akses Aplikasi**
   - Buka web browser Anda dan akses: `http://localhost:8080/`

---

## 🔑 Akun Default (Seeder)

Setelah aplikasi pertama kali dijalankan, sistem secara otomatis menambahkan beberapa data awal agar aplikasi siap didemonstrasikan.

| Role | Username | Password | Keterangan |
| :--- | :--- | :--- | :--- |
| **ADMIN** | `admin` | `admin123` | Akses penuh manajemen sistem. |
| **WARGA** | `warga123` | `warga123` | Contoh akun warga pertama. |

*(Anda dapat menambah pengguna lain melalui Dashboard Admin)*

---

## 📄 API Endpoints Tambahan
Project ini awalnya berbasis murni REST API yang mengembalikan `JSON`, sebelum akhirnya ditambahkan tampilan *Frontend* Thymeleaf untuk kemudahan demonstrasi. Akses REST API masih dipertahankan:
- `GET /api/users`
- `GET /api/categories`
- `GET /api/wastes`
- `GET /api/transactions`
- `GET /api/reports/total`

---
*Dibuat untuk keperluan Tugas Akhir Pemrograman Berorientasi Objek (PBO).*
