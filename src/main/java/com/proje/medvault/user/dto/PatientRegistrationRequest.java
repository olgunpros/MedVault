package com.proje.medvault.user.dto;

import com.proje.medvault.common.RegexPatterns;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

// Hasta kaydi icin gelen veriler DTO seviyesinde dogrulanir.
public class PatientRegistrationRequest {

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
    @Pattern(regexp = RegexPatterns.IBAN_TR, message = "Gecersiz TR IBAN")
    private String iban;

    @NotBlank
    @Pattern(regexp = RegexPatterns.INSURANCE_POLICY, message = "Poliçe numarasi POL-12345678 formatinda olmalidir")
    private String insurancePolicyNumber;

    @Pattern(regexp = RegexPatterns.CREDIT_CARD, message = "Kart 16 haneli olmalidir")
    private String emergencyContactCard;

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

    public String getIban() {
        return iban;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    public String getInsurancePolicyNumber() {
        return insurancePolicyNumber;
    }

    public void setInsurancePolicyNumber(String insurancePolicyNumber) {
        this.insurancePolicyNumber = insurancePolicyNumber;
    }

    public String getEmergencyContactCard() {
        return emergencyContactCard;
    }

    public void setEmergencyContactCard(String emergencyContactCard) {
        this.emergencyContactCard = emergencyContactCard;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
