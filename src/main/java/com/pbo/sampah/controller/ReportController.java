package com.pbo.sampah.controller;

import com.pbo.sampah.dto.CategoryReportResponse;
import com.pbo.sampah.dto.TotalReportResponse;
import com.pbo.sampah.dto.UserReportResponse;
import com.pbo.sampah.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;

    @Autowired
    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/total")
    public ResponseEntity<TotalReportResponse> getTotalReport() {
        return new ResponseEntity<>(reportService.getTotalReport(), HttpStatus.OK);
    }

    @GetMapping("/user/{id}")
    public ResponseEntity<UserReportResponse> getUserReport(@PathVariable Long id) {
        return new ResponseEntity<>(reportService.getUserReport(id), HttpStatus.OK);
    }

    @GetMapping("/category")
    public ResponseEntity<List<CategoryReportResponse>> getCategoryReport() {
        return new ResponseEntity<>(reportService.getCategoryReport(), HttpStatus.OK);
    }
}
