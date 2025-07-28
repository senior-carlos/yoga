package com.sam.yoga.model.entity;

import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Value;

@Getter
@Setter
public class Admin {

    private String name;
    private String password;
}
