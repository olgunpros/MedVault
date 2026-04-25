package com.proje.medvault.document.service;

import com.proje.medvault.document.dto.CreateHealthReportRequest;
import com.proje.medvault.document.dto.ReportSummaryResponse;
import com.proje.medvault.document.entity.HealthReport;
import java.util.List;

// Saglik raporu olusturma ve dogrulama sozlesmesi.
public interface HealthReportService {

    HealthReport createReport(CreateHealthReportRequest request);

    boolean verifyReportSignature(Long reportId);

    List<ReportSummaryResponse> getAllReports();

    ReportSummaryResponse getReportById(Long reportId);
}
