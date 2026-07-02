package com.sam.yoga.enums;

public enum MailStatus {
    SUCCESS ("SUCCESS"),
    FAILED("FAILED");
    String parametr;


    MailStatus(String parametr) {
        this.parametr=parametr;
    }
}

