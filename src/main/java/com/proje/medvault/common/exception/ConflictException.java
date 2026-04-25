package com.proje.medvault.common.exception;

// Tekil alan cakismalari icin kullanilan uygulama istisnasi.
public class ConflictException extends RuntimeException {

    public ConflictException(String message) {
        super(message);
    }
}
