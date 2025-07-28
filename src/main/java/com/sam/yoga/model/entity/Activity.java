package com.sam.yoga.model.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.sam.yoga.enums.Courses;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "activity", schema = "public")
public class Activity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    @Column(length = 44, name = "time_chose_course", nullable = false)
    private LocalDateTime dateTime;

    @Column(length = 44, name = "type_course", nullable = false, updatable = false)
    @Enumerated(EnumType.STRING)
    private Courses course;

    @ManyToOne(cascade = CascadeType.MERGE)
    @JoinColumn(name = "user_id")
    @JsonIgnore
    private User user;

    @Builder(builderMethodName = "createActivity")
    public Activity(LocalDateTime localDateTime, Courses course, User user) {
        this.dateTime = localDateTime;
        this.course = course;
        this.user=user;

    }

    @Builder(builderMethodName = "createActivityWithoutUser")
    public Activity(LocalDateTime localDateTime, Courses course) {
        this.dateTime = localDateTime;
        this.course = course;
    }
}
