package com.security.demo.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(name = "student_name")
    private String name;
    @Column(unique = true)
    private String registrationNumber;
    private String department;
    @CreationTimestamp
    private LocalDateTime registrationDate;

    @ManyToMany
    private Set<Course> courses = new HashSet<>();

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;
}
