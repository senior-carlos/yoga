package com.sam.yoga.model.entity;

import com.sam.yoga.config.security.EncryptorConvertor;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "yogs",schema = "public")
@AllArgsConstructor
@NoArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(length = 44)
    private Long id;

    @Convert(converter = EncryptorConvertor.class)
    @Size(min = 2, max = 500)
    private String name;


    @NotBlank
    @Convert(converter = EncryptorConvertor.class)
    @Column(length = 500) // Увеличьте до 500 или больше
    private String email;

//    @JsonIgnore
//    @NotBlank
//    @Transient
//    @Size(min = 1, max = 32)
//    @Column(name = "first_name", nullable = false)
//    private String surname;
//
//    @JsonIgnore
//    @Transient
//    @Size(max = 32)
//    @Column(name = "last_name")
//    private String lastName;

    @Column(length = 44)
    private String comment;
//    @Transient
//    @JsonIgnore
//    @NotBlank
//    @Size(min = 11, max = 12)
//    @Pattern(regexp = "\\d{11,12}", message = "Phone number must contain 11 or 12 digits")
//    private String phoneNumber;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true,fetch = FetchType.EAGER)
    private List<Activity> activities;
}

