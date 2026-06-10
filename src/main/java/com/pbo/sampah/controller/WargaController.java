package com.pbo.sampah.controller;

import com.pbo.sampah.model.WasteTransaction;
import com.pbo.sampah.repository.WasteTransactionRepository;
import com.pbo.sampah.security.CustomUserDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.pbo.sampah.model.TransactionStatus;
import com.pbo.sampah.dto.TransactionRequest;
import com.pbo.sampah.service.WasteService;
import com.pbo.sampah.service.WasteTransactionService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/warga")
public class WargaController {

    @Autowired
    private WasteTransactionRepository transactionRepository;

    @Autowired
    private WasteTransactionService transactionService;

    @Autowired
    private WasteService wasteService;

    @GetMapping("/dashboard")
    public String dashboardWarga(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        Long userId = userDetails.getIdUser();
        
        List<WasteTransaction> transactions = transactionRepository.findByUser_IdUser(userId);
        transactions.sort(Comparator.comparing(WasteTransaction::getTanggal).reversed());
        List<WasteTransaction> recentTransactions = transactions.stream().limit(5).collect(Collectors.toList());
        
        Double totalKg = transactionRepository.sumTotalSampahKgByUserId(userId);
        if (totalKg == null) {
            totalKg = 0.0;
        }

        model.addAttribute("namaWarga", userDetails.getNama());
        model.addAttribute("totalTransaksi", transactions.size());
        model.addAttribute("totalSampahKg", totalKg);
        model.addAttribute("transactions", recentTransactions);
        model.addAttribute("wastes", wasteService.getAllWastes());
        
        model.addAttribute("activeMenu", "warga-dashboard");
        return "warga/dashboard";
    }

    @GetMapping("/history")
    public String historyWarga(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        Long userId = userDetails.getIdUser();
        List<WasteTransaction> transactions = transactionRepository.findByUser_IdUser(userId);
        transactions.sort(Comparator.comparing(WasteTransaction::getTanggal).reversed());

        model.addAttribute("transactions", transactions);
        model.addAttribute("activeMenu", "warga-history");
        return "warga/history";
    }

    @PostMapping("/transactions/save")
    public String saveTransaction(@AuthenticationPrincipal CustomUserDetails userDetails,
                                  @RequestParam Long wasteId,
                                  @RequestParam Double jumlahKg,
                                  @RequestParam String tanggal,
                                  RedirectAttributes redirectAttributes) {
        try {
            TransactionRequest req = new TransactionRequest();
            req.setUserId(userDetails.getIdUser());
            req.setWasteId(wasteId);
            req.setJumlahKg(jumlahKg);
            req.setTanggal(LocalDate.parse(tanggal));
            req.setStatus(TransactionStatus.PENDING);
            transactionService.createTransaction(req);
            redirectAttributes.addFlashAttribute("successMessage", "Setoran berhasil dibuat dan menunggu konfirmasi admin.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Gagal membuat setoran: " + e.getMessage());
        }
        return "redirect:/warga/dashboard";
    }
}
