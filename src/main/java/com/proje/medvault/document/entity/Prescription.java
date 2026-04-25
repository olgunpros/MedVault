package com.proje.medvault.document.entity;

import com.proje.medvault.crypto.persistence.EncryptedStringAttributeConverter;
import com.proje.medvault.user.entity.Doctor;
import com.proje.medvault.user.entity.Patient;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.Instant;

// Recete detaylari da AES ile sifrelenir ve imzalanir.
@Entity
@Table(name = "prescriptions")
public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "doctor_id", nullable = false)
    private Doctor doctor;

    @Column(nullable = false, length = 160)
    private String title;

    @Convert(converter = EncryptedStringAttributeConverter.class)
    @Column(nullable = false, columnDefinition = "TEXT")
    private String medicationDetails;

    @Column(nullable = false, length = 64)
    private String sha256DigestHex;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String signatureBase64;

    @Column(nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    public Long getId() {
        return id;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getMedicationDetails() {
        return medicationDetails;
    }

    public void setMedicationDetails(String medicationDetails) {
        this.medicationDetails = medicationDetails;
    }

    public String getSha256DigestHex() {
        return sha256DigestHex;
    }

    public void setSha256DigestHex(String sha256DigestHex) {
        this.sha256DigestHex = sha256DigestHex;
    }

    public String getSignatureBase64() {
        return signatureBase64;
    }

    public void setSignatureBase64(String signatureBase64) {
        this.signatureBase64 = signatureBase64;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
