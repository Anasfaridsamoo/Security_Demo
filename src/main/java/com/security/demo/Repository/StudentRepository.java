package com.security.demo.Repository;

import com.security.demo.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {
    Boolean existsByRegistrationNumberAndUser_Email(String registrationNumber, String email);

    Optional<Student> findByRegistrationNumber(String registrationNumber);
}