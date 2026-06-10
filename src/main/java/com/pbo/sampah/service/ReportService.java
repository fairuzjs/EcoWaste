package com.pbo.sampah.service;

import com.pbo.sampah.dto.CategoryReportResponse;
import com.pbo.sampah.dto.TotalReportResponse;
import com.pbo.sampah.dto.UserReportResponse;

import java.util.List;

public interface ReportService {
    TotalReportResponse getTotalReport();
    UserReportResponse getUserReport(Long userId);
    List<CategoryReportResponse> getCategoryReport();
}
