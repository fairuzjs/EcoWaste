-- Initial Data Setup
INSERT INTO users (nama, alamat, no_hp, role) VALUES ('Admin Utama', 'Jl. Pusat Data 1', '08111222333', 'ADMIN');
INSERT INTO users (nama, alamat, no_hp, role) VALUES ('Budi Santoso', 'Jl. Melati No 5', '08561234567', 'WARGA');
INSERT INTO users (nama, alamat, no_hp, role) VALUES ('Siti Aminah', 'Jl. Mawar No 10', '08229876543', 'WARGA');

INSERT INTO waste_categories (nama_kategori) VALUES ('Plastik');
INSERT INTO waste_categories (nama_kategori) VALUES ('Kertas');
INSERT INTO waste_categories (nama_kategori) VALUES ('Logam');
INSERT INTO waste_categories (nama_kategori) VALUES ('Kaca');

-- Categories ID 1 = Plastik, 2 = Kertas, 3 = Logam, 4 = Kaca
INSERT INTO wastes (nama_sampah, id_category) VALUES ('Botol Plastik PET', 1);
INSERT INTO wastes (nama_sampah, id_category) VALUES ('Kantong Kresek', 1);
INSERT INTO wastes (nama_sampah, id_category) VALUES ('Kardus Bekas', 2);
INSERT INTO wastes (nama_sampah, id_category) VALUES ('Kertas HVS', 2);
INSERT INTO wastes (nama_sampah, id_category) VALUES ('Kaleng Aluminium', 3);
INSERT INTO wastes (nama_sampah, id_category) VALUES ('Besi Tua', 3);
INSERT INTO wastes (nama_sampah, id_category) VALUES ('Botol Kaca Sirup', 4);

-- Insert dummy transactions (User 2 and 3, various wastes)
INSERT INTO waste_transactions (id_user, id_waste, jumlah_kg, tanggal) VALUES (2, 1, 2.5, '2023-10-01');
INSERT INTO waste_transactions (id_user, id_waste, jumlah_kg, tanggal) VALUES (2, 3, 5.0, '2023-10-05');
INSERT INTO waste_transactions (id_user, id_waste, jumlah_kg, tanggal) VALUES (3, 2, 1.2, '2023-10-02');
INSERT INTO waste_transactions (id_user, id_waste, jumlah_kg, tanggal) VALUES (3, 5, 3.0, '2023-10-10');
