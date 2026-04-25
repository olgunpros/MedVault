package com.proje.medvault.document.entity;

import com.proje.medvault.crypto.persistence.EncryptedStringAttributeConverter;
import com.proje.medvault.user.entity.Doctor;
import com.proje.medvault.user.entity.Patient;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.Instant;

// Sifreli saglik belgesi kaydi.
@Entity
@Table(name = "health_reports")
public class HealthReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "doctor_id", nullable = false)
    private Doctor doctor;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private DocumentType documentType;

    @Column(nullable = false, length = 180)
    private String title;

    // Buyuk metin icerigi veritabanina AES-256 ile sifreli gider.
    @Convert(converter = EncryptedStringAttributeConverter.class)
    @Column(nullable = false, columnDefinition = "TEXT")
    private String encryptedContent;

    // Belgenin butunluk ozeti.
    @Column(nullable = false, length = 64)
    private String sha256DigestHex;

    // Doktor private key'i ile uretilen dijital imza.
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

    public DocumentType getDocumentType() {
        return documentType;
    }

    public void setDocumentType(DocumentType documentType) {
        this.documentType = documentType;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getEncryptedContent() {
        return encryptedContent;
    }

    public void setEncryptedContent(String encryptedContent) {
        this.encryptedContent = encryptedContent;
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
