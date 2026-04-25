package com.proje.medvault.user.dto;

import com.proje.medvault.common.RegexPatterns;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

// Doktor kaydinda lisans numarasi ve public key de alinabilir.
public class DoctorRegistrationRequest {

    @NotBlank
    @Size(min = 2, max = 80)
    private String firstName;

    @NotBlank
    @Size(min = 2, max = 80)
    private String lastName;

    @NotBlank
    @Pattern(regexp = RegexPatterns.TC_KIMLIK_NO, message = "Gecersiz T.C. kimlik numarasi")
    private String nationalId;

    @NotBlank
    @Pattern(regexp = RegexPatterns.EMAIL, message = "Gecersiz e-posta formati")
    private String email;

    @NotBlank
    @Pattern(regexp = RegexPatterns.PHONE_TR, message = "Telefon +90 ile baslamalidir")
    private String phoneNumber;

    @NotBlank
    @Pattern(regexp = RegexPatterns.DOCTOR_LICENSE, message = "Doktor sicil numarasi AA-123456 formatinda olmalidir")
    private String licenseNumber;

    @NotBlank
    @Size(min = 3, max = 120)
    private String specialty;

    @NotBlank
    @Pattern(regexp = RegexPatterns.RSA_PEM, message = "Public key PEM formatinda olmalidir")
    private String publicKeyPem;

    @NotBlank
    @Size(min = 8, max = 64)
    private String password;

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getNationalId() {
        return nationalId;
    }

    public void setNationalId(String nationalId) {
        this.nationalId = nationalId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    public String getPublicKeyPem() {
        return publicKeyPem;
    }

    public void setPublicKeyPem(String publicKeyPem) {
        this.publicKeyPem = publicKeyPem;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
