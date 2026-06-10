package com.pbo.sampah.controller;

import com.pbo.sampah.dto.CategoryReportResponse;
import com.pbo.sampah.dto.TotalReportResponse;
import com.pbo.sampah.dto.TransactionRequest;
import com.pbo.sampah.dto.UserReportResponse;
import com.pbo.sampah.model.Role;
import com.pbo.sampah.model.TransactionStatus;
import com.pbo.sampah.model.User;
import com.pbo.sampah.model.Waste;
import com.pbo.sampah.model.WasteCategory;
import com.pbo.sampah.model.WasteTransaction;
import com.pbo.sampah.service.ReportService;
import com.pbo.sampah.service.UserService;
import com.pbo.sampah.service.WasteCategoryService;
import com.pbo.sampah.service.WasteService;
import com.pbo.sampah.service.WasteTransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class PageController {

    private final ReportService reportService;
    private final WasteTransactionService transactionService;
    private final WasteCategoryService categoryService;
    private final UserService userService;
    private final WasteService wasteService;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public PageController(ReportService reportService, 
                          WasteTransactionService transactionService,
                          WasteCategoryService categoryService,
                          UserService userService,
                          WasteService wasteService,
                          PasswordEncoder passwordEncoder) {
        this.reportService = reportService;
        this.transactionService = transactionService;
        this.categoryService = categoryService;
        this.userService = userService;
        this.wasteService = wasteService;
        this.passwordEncoder = passwordEncoder;
    }

    // --- DASHBOARD ---
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        TotalReportResponse totalReport = reportService.getTotalReport();
        long totalKategori = categoryService.getAllCategories().size();
        
        model.addAttribute("totalWarga", totalReport.getTotalWarga());
        model.addAttribute("totalKategori", totalKategori);
        model.addAttribute("totalJenisSampah", totalReport.getTotalJenisSampah());
        model.addAttribute("totalTransaksi", totalReport.getTotalTransaksi());
        model.addAttribute("totalSampahKg", totalReport.getTotalSampahKg());

        List<WasteTransaction> transactions = transactionService.getAllTransactions();
        transactions.sort(Comparator.comparing(WasteTransaction::getTanggal).reversed());
        List<WasteTransaction> recentTransactions = transactions.stream().limit(10).collect(Collectors.toList());
        model.addAttribute("transactions", recentTransactions);

        List<CategoryReportResponse> categoryReports = reportService.getCategoryReport();
        model.addAttribute("categoryReports", categoryReports);

        return "dashboard";
    }

    // --- USERS PAGE ---
    @GetMapping("/users-page")
    public String usersPage(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        return "users";
    }

    @PostMapping("/users-page/save")
    public String saveUser(@RequestParam(required = false) Long idUser,
                           @RequestParam String nama,
                           @RequestParam String alamat,
                           @RequestParam String noHp,
                           @RequestParam String role,
                           @RequestParam(required = false) String username,
                           @RequestParam(required = false) String password,
                           RedirectAttributes redirectAttributes) {
        try {
            User user = new User(nama, alamat, noHp, Role.valueOf(role));
            if (username != null && !username.isEmpty()) {
                user.setUsername(username);
            }
            if (password != null && !password.isEmpty()) {
                user.setPassword(passwordEncoder.encode(password));
            }

            if (idUser != null) {
                userService.updateUser(idUser, user);
                redirectAttributes.addFlashAttribute("successMessage", "Data warga berhasil diperbarui!");
            } else {
                if (username == null || username.isEmpty() || password == null || password.isEmpty()) {
                    redirectAttributes.addFlashAttribute("errorMessage", "Username dan password wajib diisi untuk warga baru!");
                    return "redirect:/users-page";
                }
                userService.createUser(user);
                redirectAttributes.addFlashAttribute("successMessage", "Data warga berhasil ditambahkan!");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Terjadi kesalahan: " + e.getMessage());
        }
        return "redirect:/users-page";
    }

    @GetMapping("/users-page/delete/{id}")
    public String deleteUser(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            userService.deleteUser(id);
            redirectAttributes.addFlashAttribute("successMessage", "Warga berhasil dihapus!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Gagal menghapus warga. Pastikan tidak ada transaksi terkait.");
        }
        return "redirect:/users-page";
    }

    // --- CATEGORIES PAGE ---
    @GetMapping("/categories-page")
    public String categoriesPage(Model model) {
        model.addAttribute("categories", categoryService.getAllCategories());
        return "categories";
    }

    @PostMapping("/categories-page/save")
    public String saveCategory(@RequestParam(required = false) Long idCategory,
                               @RequestParam String namaKategori,
                               RedirectAttributes redirectAttributes) {
        try {
            WasteCategory cat = new WasteCategory(namaKategori);
            if (idCategory != null) {
                categoryService.updateCategory(idCategory, cat);
                redirectAttributes.addFlashAttribute("successMessage", "Kategori berhasil diperbarui!");
            } else {
                categoryService.createCategory(cat);
                redirectAttributes.addFlashAttribute("successMessage", "Kategori berhasil ditambahkan!");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Terjadi kesalahan: " + e.getMessage());
        }
        return "redirect:/categories-page";
    }

    @GetMapping("/categories-page/delete/{id}")
    public String deleteCategory(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            categoryService.deleteCategory(id);
            redirectAttributes.addFlashAttribute("successMessage", "Kategori berhasil dihapus!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Gagal menghapus kategori.");
        }
        return "redirect:/categories-page";
    }

    // --- WASTES PAGE ---
    @GetMapping("/wastes-page")
    public String wastesPage(Model model) {
        model.addAttribute("wastes", wasteService.getAllWastes());
        model.addAttribute("categories", categoryService.getAllCategories());
        return "wastes";
    }

    @PostMapping("/wastes-page/save")
    public String saveWaste(@RequestParam(required = false) Long idWaste,
                            @RequestParam String namaSampah,
                            @RequestParam Long categoryId,
                            RedirectAttributes redirectAttributes) {
        try {
            Waste waste = new Waste();
            waste.setNamaSampah(namaSampah);
            if (idWaste != null) {
                wasteService.updateWaste(idWaste, waste, categoryId);
                redirectAttributes.addFlashAttribute("successMessage", "Jenis sampah berhasil diperbarui!");
            } else {
                wasteService.createWaste(waste, categoryId);
                redirectAttributes.addFlashAttribute("successMessage", "Jenis sampah berhasil ditambahkan!");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Terjadi kesalahan: " + e.getMessage());
        }
        return "redirect:/wastes-page";
    }

    @GetMapping("/wastes-page/delete/{id}")
    public String deleteWaste(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            wasteService.deleteWaste(id);
            redirectAttributes.addFlashAttribute("successMessage", "Jenis sampah berhasil dihapus!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Gagal menghapus jenis sampah.");
        }
        return "redirect:/wastes-page";
    }

    // --- TRANSACTIONS PAGE ---
    @GetMapping("/transactions-page")
    public String transactionsPage(Model model) {
        List<WasteTransaction> transactions = transactionService.getAllTransactions();
        transactions.sort(Comparator.comparing(WasteTransaction::getTanggal).reversed());
        model.addAttribute("transactions", transactions);
        model.addAttribute("users", userService.getAllUsers());
        model.addAttribute("wastes", wasteService.getAllWastes());
        return "transactions";
    }

    @PostMapping("/transactions-page/save")
    public String saveTransaction(@RequestParam(required = false) Long idTransaction,
                                  @RequestParam Long userId,
                                  @RequestParam Long wasteId,
                                  @RequestParam Double jumlahKg,
                                  @RequestParam String tanggal,
                                  RedirectAttributes redirectAttributes) {
        try {
            TransactionRequest req = new TransactionRequest();
            req.setUserId(userId);
            req.setWasteId(wasteId);
            req.setJumlahKg(jumlahKg);
            req.setTanggal(LocalDate.parse(tanggal));
            req.setStatus(TransactionStatus.APPROVED);
            
            if (idTransaction != null) {
                transactionService.updateTransaction(idTransaction, req);
                redirectAttributes.addFlashAttribute("successMessage", "Transaksi berhasil diperbarui!");
            } else {
                transactionService.createTransaction(req);
                redirectAttributes.addFlashAttribute("successMessage", "Transaksi berhasil ditambahkan!");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Terjadi kesalahan: " + e.getMessage());
        }
        return "redirect:/transactions-page";
    }

    @GetMapping("/transactions-page/approve/{id}")
    public String approveTransaction(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            transactionService.updateTransactionStatus(id, TransactionStatus.APPROVED);
            redirectAttributes.addFlashAttribute("successMessage", "Transaksi berhasil disetujui!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Gagal menyetujui transaksi.");
        }
        return "redirect:/transactions-page";
    }

    @GetMapping("/transactions-page/reject/{id}")
    public String rejectTransaction(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            transactionService.updateTransactionStatus(id, TransactionStatus.REJECTED);
            redirectAttributes.addFlashAttribute("successMessage", "Transaksi berhasil ditolak!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Gagal menolak transaksi.");
        }
        return "redirect:/transactions-page";
    }

    @GetMapping("/transactions-page/delete/{id}")
    public String deleteTransaction(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            transactionService.deleteTransaction(id);
            redirectAttributes.addFlashAttribute("successMessage", "Transaksi berhasil dihapus!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Gagal menghapus transaksi.");
        }
        return "redirect:/transactions-page";
    }

    // --- REPORTS PAGE ---
    @GetMapping("/reports-page")
    public String reportsPage(Model model) {
        TotalReportResponse totalReport = reportService.getTotalReport();
        List<CategoryReportResponse> categoryReports = reportService.getCategoryReport();
        
        List<User> users = userService.getAllUsers();
        List<UserReportResponse> userReports = users.stream()
                .map(u -> reportService.getUserReport(u.getIdUser()))
                .collect(Collectors.toList());

        model.addAttribute("totalReport", totalReport);
        model.addAttribute("categoryReports", categoryReports);
        model.addAttribute("userReports", userReports);
        
        return "reports";
    }
}
