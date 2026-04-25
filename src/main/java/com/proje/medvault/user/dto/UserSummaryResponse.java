package com.proje.medvault.user.dto;

// Frontend secim kutulari ve tablolar icin kullanici ozeti.
public class UserSummaryResponse {

    private final Long id;
    private final String fullName;
    private final String email;
    private final String role;
    private final String secondaryValue;

    public UserSummaryResponse(Long id, String fullName, String email, String role, String secondaryValue) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.role = role;
        this.secondaryValue = secondaryValue;
    }

    public Long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getRole() {
        return role;
    }

    public String getSecondaryValue() {
        return secondaryValue;
    }
}
