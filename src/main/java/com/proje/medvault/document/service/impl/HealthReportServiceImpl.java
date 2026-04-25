package com.proje.medvault.document.service.impl;

import com.proje.medvault.common.exception.ResourceNotFoundException;
import com.proje.medvault.crypto.service.CryptoService;
import com.proje.medvault.document.dto.CreateHealthReportRequest;
import com.proje.medvault.document.dto.ReportSummaryResponse;
import com.proje.medvault.document.entity.HealthReport;
import com.proje.medvault.document.repository.HealthReportRepository;
import com.proje.medvault.document.service.HealthReportService;
import com.proje.medvault.user.entity.Doctor;
import com.proje.medvault.user.entity.Patient;
import com.proje.medvault.user.repository.DoctorRepository;
import com.proje.medvault.user.repository.PatientRepository;
import java.util.List;
import java.security.PrivateKey;
import java.security.PublicKey;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// Rapor icerigini ozetler, imzalar ve sifreli olarak saklar.
@Service
public class HealthReportServiceImpl implements HealthReportService {

    private final HealthReportRepository healthReportRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final CryptoService cryptoService;

    public HealthReportServiceImpl(
        HealthReportRepository healthReportRepository,
        PatientRepository patientRepository,
        DoctorRepository doctorRepository,
        CryptoService cryptoService
    ) {
        this.healthReportRepository = healthReportRepository;
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
        this.cryptoService = cryptoService;
    }

    @Override
    @Transactional
    public HealthReport createReport(CreateHealthReportRequest request) {
        Patient patient = patientRepository.findById(request.getPatientId())
            .orElseThrow(() -> new ResourceNotFoundException("Hasta bulunamadi"));
        Doctor doctor = doctorRepository.findById(request.getDoctorId())
            .orElseThrow(() -> new ResourceNotFoundException("Doktor bulunamadi"));

        PrivateKey privateKey = cryptoService.parsePrivateKey(request.getDoctorPrivateKeyPem());
        String digest = cryptoService.sha256Hex(request.getContent());
        String signature = cryptoService.signContent(request.getContent(), privateKey);

        HealthReport report = new HealthReport();
        report.setPatient(patient);
        report.setDoctor(doctor);
        report.setDocumentType(request.getDocumentType());
        report.setTitle(request.getTitle());
        report.setEncryptedContent(request.getContent());
        report.setSha256DigestHex(digest);
        report.setSignatureBase64(signature);
        return healthReportRepository.save(report);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean verifyReportSignature(Long reportId) {
        HealthReport report = healthReportRepository.findById(reportId)
            .orElseThrow(() -> new ResourceNotFoundException("Rapor bulunamadi"));

        // Converter sayesinde entity tarafinda cozulmus plaintext icerik okunur.
        String content = report.getEncryptedContent();
        String recalculatedDigest = cryptoService.sha256Hex(content);
        if (!recalculatedDigest.equals(report.getSha256DigestHex())) {
            return false;
        }

        PublicKey publicKey = cryptoService.parsePublicKey(report.getDoctor().getPublicKeyPem());
        return cryptoService.verifySignature(content, report.getSignatureBase64(), publicKey);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReportSummaryResponse> getAllReports() {
        return healthReportRepository.findAllByOrderByCreatedAtDesc()
            .stream()
            .map(this::toSummaryResponse)
            .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ReportSummaryResponse getReportById(Long reportId) {
        HealthReport report = healthReportRepository.findById(reportId)
            .orElseThrow(() -> new ResourceNotFoundException("Rapor bulunamadi"));
        return toSummaryResponse(report);
    }

    private ReportSummaryResponse toSummaryResponse(HealthReport report) {
        return new ReportSummaryResponse(
            report.getId(),
            report.getTitle(),
            report.getDocumentType().name(),
            report.getDoctor().getFirstName() + " " + report.getDoctor().getLastName(),
            report.getPatient().getFirstName() + " " + report.getPatient().getLastName(),
            report.getEncryptedContent(),
            report.getSha256DigestHex(),
            report.getCreatedAt().toString()
        );
    }
}
