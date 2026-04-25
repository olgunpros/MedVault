package com.proje.medvault.config;

import com.proje.medvault.crypto.config.CryptoProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

// Ozellestirilmis configuration properties siniflarini aktif eder.
@Configuration
@EnableConfigurationProperties(CryptoProperties.class)
public class ApplicationConfig {
}
