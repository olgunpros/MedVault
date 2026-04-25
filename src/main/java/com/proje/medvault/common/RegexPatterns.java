package com.proje.medvault.common;

// Hassas alanlar icin merkezi regex sabitleri.
public final class RegexPatterns {

    public static final String TC_KIMLIK_NO = "^[1-9][0-9]{10}$";
    public static final String EMAIL = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
    public static final String PHONE_TR = "^\\+90[0-9]{10}$";
    public static final String IBAN_TR = "^TR[0-9]{24}$";
    public static final String DOCTOR_LICENSE = "^[A-Z]{2}-[0-9]{6}$";
    public static final String CREDIT_CARD = "^[0-9]{16}$";
    public static final String INSURANCE_POLICY = "^POL-[0-9]{8}$";
    public static final String RSA_PEM = "^-----BEGIN (PUBLIC|PRIVATE) KEY-----[\\s\\S]+-----END (PUBLIC|PRIVATE) KEY-----\\s*$";

    private RegexPatterns() {
    }
}
