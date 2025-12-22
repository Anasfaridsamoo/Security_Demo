package com.security.demo.Dto.Request;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class CourseRequest {
    @NotEmpty(message = "Course name cannot be empty")
    private String courseName;
    @NotEmpty(message = "Credit hours cannot be empty")
    private int creditHours;

}
