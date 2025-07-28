package com.sam.yoga.model.dto;

import com.sam.yoga.annotations.CustomEmail;
import com.sam.yoga.enums.Courses;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.io.Serializable;

@Data
public class UserCoursesDto implements Serializable {
    @NotBlank
    @Pattern(regexp = "^(?:[a-zA-Z -]+|[а-яА-ЯёЁ -]+)$")
    String name;
    @CustomEmail
    String email;
    @NotNull
    Courses course;
    String courseDescription;
//    @AssertFalse(message = "Выберите курс")
//    public boolean isCourseYoga() {
//        return course != null && Courses.YOGA_EMPTY.equals(course);
//    }

}
