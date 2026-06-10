package com.pbo.sampah.config;

import com.pbo.sampah.model.Role;
import com.pbo.sampah.model.User;
import com.pbo.sampah.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Seed Admin User
        Optional<User> adminOpt = userRepository.findByUsername("admin");
        if (adminOpt.isEmpty()) {
            User admin = new User();
            admin.setNama("Admin Utama");
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole(Role.ADMIN);
            admin.setAlamat("Kantor Pusat EcoWaste");
            admin.setNoHp("081234567890");
            admin.setEnabled(true);
            userRepository.save(admin);
            System.out.println("Admin user seeded.");
        }

        // Seed Warga User
        Optional<User> wargaOpt = userRepository.findByUsername("danendra");
        if (wargaOpt.isEmpty()) {
            User warga = new User();
            warga.setNama("Danendra Fairuz Syahla");
            warga.setUsername("danendra");
            warga.setPassword(passwordEncoder.encode("warga123"));
            warga.setRole(Role.WARGA);
            warga.setAlamat("Jl. Merdeka No. 1");
            warga.setNoHp("089876543210");
            warga.setEnabled(true);
            userRepository.save(warga);
            System.out.println("Warga user seeded.");
        }
    }
}
