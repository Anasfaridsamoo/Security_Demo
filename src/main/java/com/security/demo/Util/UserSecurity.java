package com.security.demo.Util;

import com.security.demo.Repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserSecurity {
    private final StudentRepository studentRepository;

    public boolean isStudentOwner(String studentId, Authentication authentication) {

        boolean isAdmin = authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        if (isAdmin) return true;

        String loggedEmail = authentication.getName();

        return studentRepository.existsByRegistrationNumberAndUser_Email(studentId, loggedEmail);
    }

}
