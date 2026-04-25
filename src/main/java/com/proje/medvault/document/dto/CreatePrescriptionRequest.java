package com.proje.medvault.document.dto;

import com.proje.medvault.common.RegexPatterns;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

// Recete olusturma istegi icin DTO.
public class CreatePrescriptionRequest {

    @NotNull
    private Long patientId;

    @NotNull
    private Long doctorId;

    @NotBlank
    @Size(min = 3, max = 160)
    private String title;

    @NotBlank
    @Size(min = 10, max = 10000)
    private String medicationDetails;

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

    public String getDoctorPrivateKeyPem() {
        return doctorPrivateKeyPem;
    }

    public void setDoctorPrivateKeyPem(String doctorPrivateKeyPem) {
        this.doctorPrivateKeyPem = doctorPrivateKeyPem;
    }
}
