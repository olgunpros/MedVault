package com.proje.medvault.document.dto;

// Frontend liste ekranlari icin rapor ozeti.
public class ReportSummaryResponse {

    private final Long id;
    private final String title;
    private final String type;
    private final String doctorName;
    private final String patientName;
    private final String content;
    private final String sha256DigestHex;
    private final String createdAt;

    public ReportSummaryResponse(
        Long id,
        String title,
        String type,
        String doctorName,
        String patientName,
        String content,
        String sha256DigestHex,
        String createdAt
    ) {
        this.id = id;
        this.title = title;
        this.type = type;
        this.doctorName = doctorName;
        this.patientName = patientName;
        this.content = content;
        this.sha256DigestHex = sha256DigestHex;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getType() {
        return type;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public String getPatientName() {
        return patientName;
    }

    public String getContent() {
        return content;
    }

    public String getSha256DigestHex() {
        return sha256DigestHex;
    }

    public String getCreatedAt() {
        return createdAt;
    }
}
