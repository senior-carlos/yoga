package com.sam.yoga.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.encrypt.Encryptors;
import org.springframework.security.crypto.encrypt.TextEncryptor;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class CryptoService {

    private final TextEncryptor encryptor;

    public CryptoService(@Value("${ENCRYPTION_PASSWORD}") String password,
                         @Value("${ENCRYPTION_SALT}") String salt) {
        this.encryptor = Encryptors.text(password, salt); // AES-256/GCM
    }

    public String encrypt(String data) {
        if (data == null) {
            log.warn("Попытка зашифровать null значение.");
            return null;
        }
        String encrypted = encryptor.encrypt(data);
        log.info("Успешно зашифровано: {}", encrypted);
        return encrypted;
    }

    public String decrypt(String encryptedData) {
        if (encryptedData == null || !isValidHex(encryptedData)) {
            log.error("Некорректный формат данных для расшифровки: {}", encryptedData);
        }
        try {
            String decrypted = encryptor.decrypt(encryptedData);
            log.info("Успешно расшифровано: {}", decrypted);
            return decrypted;
        } catch (Exception e) {
            log.error("Ошибка при расшифровке данных: {}", encryptedData, e);
            throw e;
        }
    }

    private boolean isValidHex(String str) {
        return str.matches("[0-9A-Fa-f]+") && str.length() % 2 == 0;
    }
}

