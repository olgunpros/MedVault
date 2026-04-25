package com.proje.medvault.common.dto;

import java.time.Instant;
import java.util.List;

// Tum hata cevaplarini tek formata toplar.
public class ApiErrorResponse {

    private final Instant timestamp = Instant.now();
    private final int status;
    private final String message;
    private final List<String> details;

    public ApiErrorResponse(int status, String message, List<String> details) {
        this.status = status;
        this.message = message;
        this.details = details;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public int getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public List<String> getDetails() {
        return details;
    }
}
