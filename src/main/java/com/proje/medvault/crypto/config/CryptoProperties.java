package com.proje.medvault.crypto.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

// AES anahtar turetimi icin kullanilan uygulama ayarlari.
@ConfigurationProperties(prefix = "medvault.crypto")
public class CryptoProperties {

    private String masterSecret;

    public String getMasterSecret() {
        return masterSecret;
    }

    public void setMasterSecret(String masterSecret) {
        this.masterSecret = masterSecret;
    }
}
