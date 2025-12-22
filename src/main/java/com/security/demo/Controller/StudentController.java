package com.security.demo.Controller;

import com.security.demo.Dto.Request.StudentRequest;
import com.security.demo.Dto.Response.StudentResponse;
import com.security.demo.Exception.ApiResponse;
import com.security.demo.Service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;

    @PostMapping("/{userid}")
    ResponseEntity<StudentResponse> createStudent(@Valid @RequestBody StudentRequest studentRequest, @PathVariable Long userid) {
        StudentResponse studentResponse = studentService.createStudent(studentRequest, userid);
        return new ResponseEntity<>(studentResponse, HttpStatus.CREATED);
    }

    @PutMapping("/{studentId}")
    ResponseEntity<StudentResponse> updateStudent(@Valid @RequestBody StudentRequest studentRequest, @PathVariable Long studentId) {
        StudentResponse studentResponse = studentService.updateStudent(studentRequest, studentId);
        return ResponseEntity.ok(studentResponse);
    }

    @DeleteMapping("/{studentId}")
    ResponseEntity<ApiResponse> deleteStudent(@PathVariable Long studentId) {
        studentService.deleteStudent(studentId);
        return ResponseEntity.ok(new ApiResponse("Student deleted successfully", HttpStatus.OK));
    }

    @PreAuthorize("@userSecurity.isStudentOwner(#studentId,authentication)")
    @GetMapping("/{studentId}")
    ResponseEntity<StudentResponse> getStudentById(@PathVariable String studentId) {
        StudentResponse studentResponse = studentService.getStudentById(studentId);
        return ResponseEntity.ok(studentResponse);
    }

    @PutMapping("/{studentId}/courses/{courseId}")
    ResponseEntity<StudentResponse> SetCourse(@PathVariable Long studentId, @PathVariable Long courseId) {
        StudentResponse studentResponse = studentService.addCourseToStudent(studentId, courseId);
        return ResponseEntity.ok(studentResponse);
    }
}

