package com.security.demo.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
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

    @LastModifiedDate
    @Column(insertable = false)
    private LocalDateTime modifiedDate;
    @CreatedBy
    @Column(updatable = false, nullable = false)
    private Long createdBy;
    @LastModifiedBy
    @Column(insertable = false)
    private Long updatedBy;

    @ManyToMany
    private Set<Course> courses = new HashSet<>();

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;
}
