package com.proje.medvault.document.controller;

import com.proje.medvault.document.dto.CreateHealthReportRequest;
import com.proje.medvault.document.dto.HealthReportResponse;
import com.proje.medvault.document.dto.ReportSummaryResponse;
import com.proje.medvault.document.service.HealthReportService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

// Saglik raporu olusturma ve imza dogrulama endpoint'leri.
@RestController
@RequestMapping("/api/v1/reports")
public class HealthReportController {

    private final HealthReportService healthReportService;

    public HealthReportController(HealthReportService healthReportService) {
        this.healthReportService = healthReportService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public HealthReportResponse createReport(@Valid @RequestBody CreateHealthReportRequest request) {
        HealthReportResponse response = toResponse(healthReportService.createReport(request));
        return response;
    }

    @GetMapping
    public List<ReportSummaryResponse> getReports() {
        return healthReportService.getAllReports();
    }

    @GetMapping("/{reportId}")
    public ReportSummaryResponse getReport(@PathVariable Long reportId) {
        return healthReportService.getReportById(reportId);
    }

    private HealthReportResponse toResponse(com.proje.medvault.document.entity.HealthReport report) {
        return new HealthReportResponse(
            report.getId(),
            report.getTitle(),
            report.getDocumentType().name(),
            report.getSha256DigestHex()
        );
    }

    @GetMapping("/{reportId}/verify-signature")
    public boolean verifySignature(@PathVariable Long reportId) {
        return healthReportService.verifyReportSignature(reportId);
    }
}
