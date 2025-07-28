package com.sam.yoga.enums;


public enum TelegramLanguages {
    ENGLISH("en"),
    RUSSIAN("ru");

    private final String code;

    TelegramLanguages(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public static TelegramLanguages fromCode(String code) {
        for (TelegramLanguages lang : TelegramLanguages.values()) {
            if (lang.getCode().equalsIgnoreCase(code)) {
                return lang;
            }
        }
        return null; 
    }
}