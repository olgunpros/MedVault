package com.proje.medvault.document.dto;

import com.proje.medvault.common.RegexPatterns;
import com.proje.medvault.document.entity.DocumentType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

// Saglik raporu olustururken giren veri.
public class CreateHealthReportRequest {

    @NotNull
    private Long patientId;

    @NotNull
    private Long doctorId;

    @NotNull
    private DocumentType documentType;

    @NotBlank
    @Size(min = 3, max = 180)
    private String title;

    @NotBlank
    @Size(min = 10, max = 10000)
    private String content;

    @NotBlank
    @Pattern(regexp = RegexPatterns.RSA_PEM, message = "Private key PEM formatinda olmalidir")
    private String doctorPrivateKeyPem;

    public Long getPatientId() {
        return patientId;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }

    public Long getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(Long doctorId) {
        this.doctorId = doctorId;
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

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getDoctorPrivateKeyPem() {
        return doctorPrivateKeyPem;
    }

    public void setDoctorPrivateKeyPem(String doctorPrivateKeyPem) {
        this.doctorPrivateKeyPem = doctorPrivateKeyPem;
    }
}
