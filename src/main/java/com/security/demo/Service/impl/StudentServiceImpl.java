package com.security.demo.Service.impl;

import com.security.demo.Dto.Request.StudentRequest;
import com.security.demo.Dto.Response.StudentResponse;
import com.security.demo.Entity.Course;
import com.security.demo.Entity.Student;
import com.security.demo.Entity.User;
import com.security.demo.Repository.CourseRepository;
import com.security.demo.Repository.StudentRepository;
import com.security.demo.Repository.UserRepo;
import com.security.demo.Service.StudentService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    private final UserRepo userRepository;
    private final CourseRepository courseRepository;
    private final ModelMapper mapper;

    @Transactional
    @Override
    public StudentResponse createStudent(StudentRequest studentRequest, Long userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new IllegalArgumentException("User not found"));
        Student student = mapper.map(studentRequest, Student.class);
        student.setUser(user);
        return mapper.map(studentRepository.save(student), StudentResponse.class);
    }

    @Override
    @Transactional
    public StudentResponse updateStudent(StudentRequest studentRequest, Long studentId) {
        Student student = studentRepository.findById(studentId).orElseThrow(() -> new IllegalArgumentException("User not found"));
        mapper.map(studentRequest, student);
        return mapper.map(student, StudentResponse.class);
    }


    @Override
    public StudentResponse getStudentById(String studentId) {
        Student student = studentRepository.findByRegistrationNumber(studentId).orElseThrow(() -> new IllegalArgumentException("Student not found"));
        return mapper.map(student, StudentResponse.class);
    }

    @Override
    public void deleteStudent(Long studentId) {
        Student student = studentRepository.findById(studentId).orElseThrow(() -> new IllegalArgumentException("User not found"));
        studentRepository.delete(student);

    }

    @Transactional
    @Override
    public StudentResponse addCourseToStudent(Long studentId, Long courseId) {
        Student student = studentRepository.findById(studentId).orElseThrow(() -> new IllegalArgumentException("Student not found"));
        Course course = courseRepository.findById(courseId).orElseThrow(() -> new IllegalArgumentException("Course not found"));
        if (!student.getCourses().contains(course)) {
            student.getCourses().add(course);
        } else throw new IllegalArgumentException("Student is already enrolled in this course");
        return mapper.map(student, StudentResponse.class);
    }
}
