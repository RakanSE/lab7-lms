package com.example.learningmanagementsystem.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Course {

    @NotEmpty(message = "ID cannot be empty")
    private String id;

    @NotEmpty(message = "Title cannot be empty")
    @Size(min = 3, message = "Title length should be more than 2")
    private String title;

    @NotEmpty(message = "Instructor cannot be empty")
    private String instructor;

    @NotNull(message = "Capacity cannot be empty")
    @Min(value = 1, message = "Capacity should be at least 1")
    private int capacity;

    private int enrolledStudents;

    private Boolean isOpen;
}