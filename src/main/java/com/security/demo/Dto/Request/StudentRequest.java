package com.security.demo.Dto.Request;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

@AllArgsConstructor
@Data
public class StudentRequest {
    @NotEmpty(message = "Name cannot be empty")
    @Length(min = 2, max = 50, message = "Name must be between 2 and 25 characters")
    private String name;
    @NotEmpty(message = "Registration Number cannot be empty")
    private String registrationNumber;
    @NotEmpty(message = "Department cannot be empty")
    private String department;


}
