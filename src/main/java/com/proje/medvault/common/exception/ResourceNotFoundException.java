package com.proje.medvault.common.exception;

// Kayit bulunamadiginda fırlatilan uygulama istisnasi.
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
