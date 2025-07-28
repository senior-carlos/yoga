package com.sam.yoga.config.security;


import com.sam.yoga.service.CryptoService;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Converter
@RequiredArgsConstructor
@Component
@Slf4j
public class EncryptorConvertor implements AttributeConverter<String, String> {

    private final CryptoService cryptoService;

    @Override
    public String convertToDatabaseColumn(String attribute) {
        if (attribute == null) {
            log.warn("Попытка зашифровать null значение.");
            return null;
        }
        log.info("Шифруем значение: {}", attribute);
        String encrypted = cryptoService.encrypt(attribute);
        log.info("Зашифрованное значение: {}", encrypted);
        return encrypted;
    }

    @Override
    public String convertToEntityAttribute(String dbData) {
        if (dbData == null) {
            log.warn("Попытка расшифровать null значение.");
            return null;
        }
        log.info("Расшифровываем значение: {}", dbData);
        return cryptoService.decrypt(dbData);
    }
}
