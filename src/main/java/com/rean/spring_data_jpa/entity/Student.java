package com.rean.spring_data_jpa.entity;

import com.rean.spring_data_jpa.enumation.StudentStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fistName;
    private String lastName;
    private String email;
    private Boolean gpa;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private StudentStatus status;

    private Address address;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
    private Department department;

//    @ManyToMany
//    @JoinTable(
//            name = "student_courses",
//            joinColumns = @JoinColumn(name = "student_id"),
//            inverseJoinColumns = @JoinColumn(name = "course_id")
//    )
//    private Set<Course> courses = new HashSet<>();

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

