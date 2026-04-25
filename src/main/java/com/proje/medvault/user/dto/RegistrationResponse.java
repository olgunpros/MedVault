package com.proje.medvault.user.dto;

// Kayit sonunda istemciye donulen minimal cevap.
public class RegistrationResponse {

    private final Long id;
    private final String role;
    private final String email;

    public RegistrationResponse(Long id, String role, String email) {
        this.id = id;
        this.role = role;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public String getRole() {
        return role;
    }

    public String getEmail() {
        return email;
    }
}
