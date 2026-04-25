package com.proje.medvault.crypto.persistence;

import com.proje.medvault.crypto.service.CryptoService;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

// Entity alanlarini veritabanina yazarken otomatik AES-256-GCM sifreler.
@Converter
public class EncryptedStringAttributeConverter implements AttributeConverter<String, String> {

    @Override
    public String convertToDatabaseColumn(String attribute) {
        if (attribute == null || attribute.isBlank()) {
            return attribute;
        }
        return cryptoService().encryptWithAesGcm(attribute);
    }

    @Override
    public String convertToEntityAttribute(String dbData) {
        if (dbData == null || dbData.isBlank()) {
            return dbData;
        }
        return cryptoService().decryptWithAesGcm(dbData);
    }

    private CryptoService cryptoService() {
        return ApplicationContextProvider.getBean(CryptoService.class);
    }
}
