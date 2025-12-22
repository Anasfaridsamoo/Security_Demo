package com.security.demo.Controller;

import com.security.demo.Dto.Request.CourseRequest;
import com.security.demo.Dto.Response.CourseResponse;
import com.security.demo.Exception.ApiResponse;
import com.security.demo.Service.impl.CourseServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("admin/api/courses")
@RequiredArgsConstructor
public class CourseController {
    private final CourseServiceImpl courseService;

    @PostMapping("/")
    ResponseEntity<CourseResponse> createCourse(@RequestBody CourseRequest courseRequest) {
        CourseResponse courseResponse = courseService.createCourse(courseRequest);
        return ResponseEntity.ok(courseResponse);
    }

    @DeleteMapping("/{courseId}")
    ResponseEntity<ApiResponse> deleteCourse(@PathVariable Long courseId) {
        courseService.deleteCourse(courseId);
        return ResponseEntity.ok(new ApiResponse("Course deleted successfully", HttpStatus.OK));
    }
}
