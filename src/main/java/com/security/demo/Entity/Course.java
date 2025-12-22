package com.security.demo.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long courseId;
    @Column(unique = true)
    private String courseName;
    private int creditHours;

//    @ManyToMany(mappedBy = "courses")
//    private Set<Student> students = new HashSet<>();
}
