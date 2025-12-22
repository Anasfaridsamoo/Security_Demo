package com.security.demo.Service;

import com.security.demo.Dto.Request.StudentRequest;
import com.security.demo.Dto.Response.StudentResponse;

public interface StudentService {

    StudentResponse createStudent(StudentRequest studentRequest, Long userId);

    StudentResponse updateStudent(StudentRequest studentRequest, Long studentId);

    StudentResponse getStudentById(String studentId);

    void deleteStudent(Long studentId);

    StudentResponse addCourseToStudent(Long studentId, Long courseId);
}
