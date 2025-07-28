package com.sam.yoga.model.dto;


import lombok.Data;

import java.util.List;

@Data
public class UserUpdateDto {
    private String name;
    private List<String> courses;
}
