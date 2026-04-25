package com.proje.medvault.document.dto;

// Recete olusturma ve listeleme icin donulen cevap.
public class PrescriptionResponse {

    private final Long id;
    private final String title;
    private final String doctorName;
    private final String patientName;
    private final String medicationDetails;
    private final String sha256DigestHex;
    private final String createdAt;

    public PrescriptionResponse(
        Long id,
        String title,
        String doctorName,
        String patientName,
        String medicationDetails,
        String sha256DigestHex,
        String createdAt
    ) {
        this.id = id;
        this.title = title;
        this.doctorName = doctorName;
        this.patientName = patientName;
        this.medicationDetails = medicationDetails;
        this.sha256DigestHex = sha256DigestHex;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public String getPatientName() {
        return patientName;
    }

    public String getMedicationDetails() {
        return medicationDetails;
    }

    public String getSha256DigestHex() {
        return sha256DigestHex;
    }

    public String getCreatedAt() {
        return createdAt;
    }
}
