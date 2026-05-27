package com.ex02.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Course {

    private Long id;

    @NotBlank(message = "Course name không được để trống")
    private String courseName;

    @NotBlank(message = "Instructor không được để trống")
    private String instructor;

    @NotNull(message = "Duration hours không được để trống")
    @Min(value = 1, message = "Duration hours phải >= 1")
    private Integer durationHours;

    @NotNull(message = "Fee không được để trống")
    @Min(value = 0, message = "Fee phải >= 0")
    private Double fee;
}