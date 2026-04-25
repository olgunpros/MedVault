package com.proje.medvault.user.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;

// Doktorlara ozel alanlar ve public key bilgisi.
@Entity
@Table(name = "doctors")
public class Doctor extends User {

    @Column(nullable = false, unique = true, length = 9)
    private String licenseNumber;

    @Column(nullable = false, length = 120)
    private String specialty;

    @Lob
    @Column(nullable = false, columnDefinition = "TEXT")
    private String publicKeyPem;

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
}
