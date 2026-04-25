package com.proje.medvault.document.dto;

// Rapor olusturma sonrasinda donulen minimal cevap.
public class HealthReportResponse {

    private final Long id;
    private final String title;
    private final String documentType;
    private final String sha256DigestHex;

    public HealthReportResponse(Long id, String title, String documentType, String sha256DigestHex) {
        this.id = id;
        this.title = title;
        this.documentType = documentType;
        this.sha256DigestHex = sha256DigestHex;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDocumentType() {
        return documentType;
    }

    public String getSha256DigestHex() {
        return sha256DigestHex;
    }
}
