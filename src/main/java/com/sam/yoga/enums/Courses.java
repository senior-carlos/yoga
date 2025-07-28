package com.sam.yoga.enums;

import lombok.Getter;

//TODO add russian and english parameters
@Getter
public enum Courses {
//    YOGA_EMPTY(null),
    YOGA_PLUS_FIFTY("Йога 50 +"),
    YOGA_FOR_HEALTH("Йога - здоровье"),
    YOGA_BACK("Йога - спина"),
    YOGA_PLUS_FORTY("Йога 40 +"),
    YOGA_FOR_STOMACH("Йога - здоровье животаё"),
    YOGA_FOR_EVERYONE("Йога - для всех");
    private String parameter;

    // TODO set some parameters
    Courses(String parameter) {
        this.parameter=parameter;
    }
    public static Courses[] getParameters() {
        return values();
    }
}
