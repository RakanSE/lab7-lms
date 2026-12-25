package com.example.learningmanagementsystem.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Assignment {

    @NotEmpty(message = "ID cannot be empty")
    private String id;

    @NotEmpty(message = "Course ID cannot be empty")
    private String courseId;

    @NotEmpty(message = "Title cannot be empty")
    private String title;

    @NotNull(message = "Max grade cannot be empty")
    @Positive(message = "Max grade should be a positive number")
    private int maxGrade;

    @NotNull(message = "Due date cannot be empty")
    @FutureOrPresent(message = "Due date should be today or in the future")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dueDate;

    private Boolean isSubmitted;
}