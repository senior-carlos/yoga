package com.sam.yoga.model.dto;

import com.sam.yoga.model.entity.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.Value;

import java.io.Serializable;

/**
 * DTO for {@link User}
 */
@Data
public class UserDto implements Serializable {
    Long id;
    @Size(min = 2, max = 32)
    @NotBlank
    String name;
    @Email(message = "Invalid email format"
            , regexp = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$")
    @NotBlank
    String email;
//    @Size(min = 1, max = 32)
//    @NotBlank
//    String surname;
//    @Size(max = 32)
//    String lastName;
    String comment;
//    @Size(min = 11, max = 12)
//    @Pattern(message = "Phone number must contain 11 or 12 digits", regexp = "\\d{11,12}")
//    @NotBlank
//    String phoneNumber;
}