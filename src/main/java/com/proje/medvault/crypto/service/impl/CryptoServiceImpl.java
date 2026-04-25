package com.proje.medvault.crypto.service.impl;

import com.proje.medvault.crypto.config.CryptoProperties;
import com.proje.medvault.crypto.service.CryptoService;
import jakarta.annotation.PostConstruct;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import org.springframework.stereotype.Service;

// AES, RSA ve SHA-256 islemlerini guvenli parametrelerle uygular.
@Service
public class CryptoServiceImpl implements CryptoService {

    private static final String AES_TRANSFORMATION = "AES/GCM/NoPadding";
    private static final String RSA_KEY_WRAP_TRANSFORMATION = "RSA/ECB/OAEPWithSHA-256AndMGF1Padding";
    private static final String RSA_SIGNATURE_ALGORITHM = "SHA256withRSA";
    private static final int AES_KEY_SIZE_BITS = 256;
    private static final int PBKDF2_ITERATIONS = 65_536;
    private static final int GCM_IV_LENGTH_BYTES = 12;
    private static final int GCM_TAG_LENGTH_BITS = 128;
    private static final int SALT_LENGTH_BYTES = 16;

    private final CryptoProperties cryptoProperties;
    private final SecureRandom secureRandom = new SecureRandom();

    public CryptoServiceImpl(CryptoProperties cryptoProperties) {
        this.cryptoProperties = cryptoProperties;
    }

    @PostConstruct
    void validateMasterSecret() {
        String masterSecret = cryptoProperties.getMasterSecret();
        if (masterSecret == null || masterSecret.length() < 14) {
            throw new IllegalStateException("medvault.crypto.master-secret en az 14 karakter olmalidir");
        }
    }

    @Override
    public String encryptWithAesGcm(String plaintext) {
        try {
            byte[] salt = randomBytes(SALT_LENGTH_BYTES);
            byte[] iv = randomBytes(GCM_IV_LENGTH_BYTES);
            SecretKey secretKey = deriveAesKey(salt);

            Cipher cipher = Cipher.getInstance(AES_TRANSFORMATION);
            cipher.init(Cipher.ENCRYPT_MODE, secretKey, new GCMParameterSpec(GCM_TAG_LENGTH_BITS, iv));
            byte[] cipherText = cipher.doFinal(plaintext.getBytes(StandardCharsets.UTF_8));

            // Format: salt:iv:ciphertext seklinde Base64 parcalari.
            return Base64.getEncoder().encodeToString(salt)
                + ":" + Base64.getEncoder().encodeToString(iv)
                + ":" + Base64.getEncoder().encodeToString(cipherText);
        } catch (GeneralSecurityException exception) {
            throw new IllegalStateException("AES sifreleme basarisiz oldu", exception);
        }
    }

    @Override
    public String decryptWithAesGcm(String encryptedPayload) {
        try {
            String[] parts = encryptedPayload.split(":");
            if (parts.length != 3) {
                throw new IllegalArgumentException("Sifreli veri formati gecersiz");
            }

            byte[] salt = Base64.getDecoder().decode(parts[0]);
            byte[] iv = Base64.getDecoder().decode(parts[1]);
            byte[] cipherText = Base64.getDecoder().decode(parts[2]);
            SecretKey secretKey = deriveAesKey(salt);

            Cipher cipher = Cipher.getInstance(AES_TRANSFORMATION);
            cipher.init(Cipher.DECRYPT_MODE, secretKey, new GCMParameterSpec(GCM_TAG_LENGTH_BITS, iv));
            byte[] plainText = cipher.doFinal(cipherText);
            return new String(plainText, StandardCharsets.UTF_8);
        } catch (GeneralSecurityException exception) {
            throw new IllegalStateException("AES sifre cözme basarisiz oldu", exception);
        }
    }

    @Override
    public String sha256Hex(String content) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashed = digest.digest(content.getBytes(StandardCharsets.UTF_8));
            return bytesToHex(hashed);
        } catch (GeneralSecurityException exception) {
            throw new IllegalStateException("SHA-256 ozet hesaplanamadi", exception);
        }
    }

    @Override
    public String signContent(String content, PrivateKey privateKey) {
        try {
            Signature signature = Signature.getInstance(RSA_SIGNATURE_ALGORITHM);
            signature.initSign(privateKey, secureRandom);
            signature.update(content.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(signature.sign());
        } catch (GeneralSecurityException exception) {
            throw new IllegalStateException("Dijital imza uretilemedi", exception);
        }
    }

    @Override
    public boolean verifySignature(String content, String signatureBase64, PublicKey publicKey) {
        try {
            Signature signature = Signature.getInstance(RSA_SIGNATURE_ALGORITHM);
            signature.initVerify(publicKey);
            signature.update(content.getBytes(StandardCharsets.UTF_8));
            return signature.verify(Base64.getDecoder().decode(signatureBase64));
        } catch (GeneralSecurityException exception) {
            throw new IllegalStateException("Imza dogrulamasi basarisiz oldu", exception);
        }
    }

    @Override
    public PublicKey parsePublicKey(String pem) {
        try {
            String cleanedPem = stripPemHeaders(pem);
            byte[] decoded = Base64.getDecoder().decode(cleanedPem);
            X509EncodedKeySpec keySpec = new X509EncodedKeySpec(decoded);
            return KeyFactory.getInstance("RSA").generatePublic(keySpec);
        } catch (GeneralSecurityException exception) {
            throw new IllegalStateException("Public key okunamadi", exception);
        }
    }

    @Override
    public PrivateKey parsePrivateKey(String pem) {
        try {
            String cleanedPem = stripPemHeaders(pem);
            byte[] decoded = Base64.getDecoder().decode(cleanedPem);
            PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(decoded);
            return KeyFactory.getInstance("RSA").generatePrivate(keySpec);
        } catch (GeneralSecurityException exception) {
            throw new IllegalStateException("Private key okunamadi", exception);
        }
    }

    @Override
    public SecretKey generateAesSessionKey() {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
            keyGenerator.init(AES_KEY_SIZE_BITS, secureRandom);
            return keyGenerator.generateKey();
        } catch (GeneralSecurityException exception) {
            throw new IllegalStateException("AES oturum anahtari uretilemedi", exception);
        }
    }

    @Override
    public String wrapSecretKey(SecretKey secretKey, PublicKey publicKey) {
        try {
            Cipher cipher = Cipher.getInstance(RSA_KEY_WRAP_TRANSFORMATION);
            cipher.init(Cipher.WRAP_MODE, publicKey, secureRandom);
            return Base64.getEncoder().encodeToString(cipher.wrap(secretKey));
        } catch (GeneralSecurityException exception) {
            throw new IllegalStateException("Simetrik anahtar sarilamadi", exception);
        }
    }

    @Override
    public SecretKey unwrapSecretKey(String wrappedSecretKeyBase64, PrivateKey privateKey) {
        try {
            Cipher cipher = Cipher.getInstance(RSA_KEY_WRAP_TRANSFORMATION);
            cipher.init(Cipher.UNWRAP_MODE, privateKey);
            return (SecretKey) cipher.unwrap(
                Base64.getDecoder().decode(wrappedSecretKeyBase64),
                "AES",
                Cipher.SECRET_KEY
            );
        } catch (GeneralSecurityException exception) {
            throw new IllegalStateException("Simetrik anahtar acilamadi", exception);
        }
    }

    private SecretKey deriveAesKey(byte[] salt) throws GeneralSecurityException {
        PBEKeySpec keySpec = new PBEKeySpec(
            cryptoProperties.getMasterSecret().toCharArray(),
            salt,
            PBKDF2_ITERATIONS,
            AES_KEY_SIZE_BITS
        );
        SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        byte[] keyBytes = factory.generateSecret(keySpec).getEncoded();
        return new SecretKeySpec(keyBytes, "AES");
    }

    private byte[] randomBytes(int size) {
        byte[] bytes = new byte[size];
        secureRandom.nextBytes(bytes);
        return bytes;
    }

    private String stripPemHeaders(String pem) {
        return pem
            .replace("-----BEGIN PUBLIC KEY-----", "")
            .replace("-----END PUBLIC KEY-----", "")
            .replace("-----BEGIN PRIVATE KEY-----", "")
            .replace("-----END PRIVATE KEY-----", "")
            .replaceAll("\\s", "");
    }

    private String bytesToHex(byte[] bytes) {
        StringBuilder builder = new StringBuilder(bytes.length * 2);
        for (byte current : bytes) {
            builder.append(String.format("%02x", current));
        }
        return builder.toString();
    }
}
