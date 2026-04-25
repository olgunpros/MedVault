package com.proje.medvault.crypto.service;

// Parola hashleme ve dogrulama islemleri icin sozlesme.
public interface PasswordService {

    // BCrypt ile salted hash uretir.
    String hashPassword(String rawPassword);

    // Kullanici girdisini hash ile karsilastirir.
    boolean matches(String rawPassword, String encodedPassword);
}
