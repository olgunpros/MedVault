package com.proje.medvault.user.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

// Hastalara ozel alanlar.
@Entity
@Table(name = "patients")
public class Patient extends User {

    @Column(nullable = false, unique = true, length = 26)
    private String iban;

    @Column(nullable = false, unique = true, length = 12)
    private String insurancePolicyNumber;

    @Column(length = 16)
    private String emergencyContactCard;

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
}
