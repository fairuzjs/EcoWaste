package com.pbo.sampah.service.impl;

import com.pbo.sampah.dto.CategoryReportResponse;
import com.pbo.sampah.dto.TotalReportResponse;
import com.pbo.sampah.dto.UserReportResponse;
import com.pbo.sampah.model.User;
import com.pbo.sampah.model.WasteCategory;
import com.pbo.sampah.model.WasteTransaction;
import com.pbo.sampah.repository.UserRepository;
import com.pbo.sampah.repository.WasteCategoryRepository;
import com.pbo.sampah.repository.WasteRepository;
import com.pbo.sampah.repository.WasteTransactionRepository;
import com.pbo.sampah.service.ReportService;
import com.pbo.sampah.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReportServiceImpl implements ReportService {

    private final WasteTransactionRepository transactionRepository;
    private final UserRepository userRepository;
    private final WasteRepository wasteRepository;
    private final WasteCategoryRepository categoryRepository;
    private final UserService userService;

    @Autowired
    public ReportServiceImpl(WasteTransactionRepository transactionRepository, 
                             UserRepository userRepository, 
                             WasteRepository wasteRepository,
                             WasteCategoryRepository categoryRepository,
                             UserService userService) {
        this.transactionRepository = transactionRepository;
        this.userRepository = userRepository;
        this.wasteRepository = wasteRepository;
        this.categoryRepository = categoryRepository;
        this.userService = userService;
    }

    @Override
    public TotalReportResponse getTotalReport() {
        Long totalTransaksi = transactionRepository.count();
        Double totalSampahKg = transactionRepository.sumTotalSampahKg();
        Long totalWarga = userRepository.count();
        Long totalJenisSampah = wasteRepository.count();

        return new TotalReportResponse(totalTransaksi, totalSampahKg, totalWarga, totalJenisSampah);
    }

    @Override
    public UserReportResponse getUserReport(Long userId) {
        User user = userService.getUserById(userId);
        List<WasteTransaction> transactions = transactionRepository.findByUser_IdUser(userId);
        Double totalSampahKg = transactionRepository.sumTotalSampahKgByUserId(userId);
        
        return new UserReportResponse(user.getIdUser(), user.getNama(), (long) transactions.size(), totalSampahKg, transactions);
    }

    @Override
    public List<CategoryReportResponse> getCategoryReport() {
        List<WasteCategory> categories = categoryRepository.findAll();
        
        return categories.stream().map(category -> {
            Double totalSampahKg = transactionRepository.sumTotalSampahKgByCategoryId(category.getIdCategory());
            return new CategoryReportResponse(category.getNamaKategori(), totalSampahKg);
        }).collect(Collectors.toList());
    }
}
