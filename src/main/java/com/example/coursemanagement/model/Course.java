package com.example.coursemanagement.model;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Course {

    private Long id;

    private String courseName;

    private String instructor;

    private Integer durationHours;

    private Double fee;
}