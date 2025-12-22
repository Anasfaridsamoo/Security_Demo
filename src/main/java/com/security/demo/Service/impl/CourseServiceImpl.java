package com.security.demo.Service.impl;

import com.security.demo.Dto.Request.CourseRequest;
import com.security.demo.Dto.Response.CourseResponse;
import com.security.demo.Entity.Course;
import com.security.demo.Repository.CourseRepository;
import com.security.demo.Service.CourseService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {
    private final CourseRepository courseRepository;
    private final ModelMapper mapper;

    @Override
    @Transactional
    public CourseResponse createCourse(CourseRequest courseRequest) {
        Course course = mapper.map(courseRequest, Course.class);
        return mapper.map(courseRepository.save(course), CourseResponse.class);
    }

    @Override
    public void deleteCourse(Long courseId) {
        Course course = courseRepository.findById(courseId).orElseThrow(() -> new IllegalArgumentException("Course not found"));
        courseRepository.delete(course);
    }
}
