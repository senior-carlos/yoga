package com.sam.yoga.model.dto;

import com.sam.yoga.model.entity.Activity;
import com.sam.yoga.enums.Courses;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * DTO for {@link Activity}
 */
@Data
public class ActivityDto implements Serializable {
    LocalDateTime dateTime;
    Courses course;
    String  courseDescription;
}