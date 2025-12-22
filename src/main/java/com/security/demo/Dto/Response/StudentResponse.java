package com.security.demo.Dto.Response;
import lombok.Data;

import java.util.Set;

@Data
public class StudentResponse {
    private long id;
    private String name;
    private String RegistrationNumber;
    private String Department;

    private UserResponse user;

    private Set<CourseResponse> courses;
}
