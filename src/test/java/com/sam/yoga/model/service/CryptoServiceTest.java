package com.sam.yoga.model.service;

import com.sam.yoga.service.CryptoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CryptoServiceTest {
    private static final String text = "to_encrypt_password_text";
    private CryptoService cryptoService;
    private static final String TEST_PASSWORD = "testPassword123";
    private static final String TEST_SALT = "1234567890123456"; // соль должна быть 16 байт

    @BeforeEach
    void setUp() {
        cryptoService = new CryptoService(TEST_PASSWORD, TEST_SALT);
    }

    @Test
    void encryptNull() {
        String result = cryptoService.encrypt(null);
        assertNull(result, "Возвращаться null");
    }

    @Test
    void decryptNull() {
        String result = cryptoService.decrypt(null);
        assertNull(result, "Возвращаться null");
    }

    @Test
    void encryptAndDecryptReturnRightResult() {

        String EncryptText = cryptoService.encrypt(text);
        String DecryptText = cryptoService.decrypt(EncryptText);
        assertNotEquals(text, EncryptText, "Зашифрованный текст не должен совпадать с исходным");
        assertEquals(text, DecryptText, "Расшифрованный текст должен совпадать с исходным");
    }

    @Test
    void encryptTheSameTextWithDifferntObjects() {
        String firstEncryptText = cryptoService.encrypt(text);
        String secondEncryptText = cryptoService.encrypt(text);
        assertNotEquals(firstEncryptText, secondEncryptText,
                "Шифрование одного и того же текста должно давать разные результаты из-за случайного IV");
    }

    @Test
    void encryptUnCorrectTextReturnException() {
        assertThrows(IllegalArgumentException.class,
                () -> cryptoService.decrypt(text+" да вот так"),
                "При расшифровке некорректного текста должно быть выброшено исключение");
    }
}