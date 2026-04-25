package com.proje.medvault.crypto.service;

import java.security.PrivateKey;
import java.security.PublicKey;
import javax.crypto.SecretKey;

// Kriptografik operasyonlar icin ana servis sozlesmesi.
public interface CryptoService {

    // Rastgele salt ve IV ile AES-256-GCM sifreleme yapar.
    String encryptWithAesGcm(String plaintext);

    // Saklanan AES-256-GCM verisini cozer.
    String decryptWithAesGcm(String encryptedPayload);

    // SHA-256 ile hex formatinda ozet uretir.
    String sha256Hex(String content);

    // RSA private key ile SHA-256 tabanli dijital imza uretir.
    String signContent(String content, PrivateKey privateKey);

    // RSA public key ile imzayi dogrular.
    boolean verifySignature(String content, String signatureBase64, PublicKey publicKey);

    // PEM icinden RSA public key nesnesi cikarir.
    PublicKey parsePublicKey(String pem);

    // PEM icinden RSA private key nesnesi cikarir.
    PrivateKey parsePrivateKey(String pem);

    // Rastgele AES session key uretir.
    SecretKey generateAesSessionKey();

    // Simetrik anahtari alicinin public key'i ile sarar.
    String wrapSecretKey(SecretKey secretKey, PublicKey publicKey);

    // Sarilmis simetrik anahtari private key ile acar.
    SecretKey unwrapSecretKey(String wrappedSecretKeyBase64, PrivateKey privateKey);
}
