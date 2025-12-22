package com.security.demo.Service;

import com.security.demo.Dto.Request.CourseRequest;
import com.security.demo.Dto.Response.CourseResponse;

public interface CourseService {
    CourseResponse createCourse(CourseRequest courseRequest);

    void deleteCourse(Long courseId);
}
