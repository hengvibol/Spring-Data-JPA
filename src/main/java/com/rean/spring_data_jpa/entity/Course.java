package com.rean.spring_data_jpa.entity;

import com.rean.spring_data_jpa.enumation.CourseStatus;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "courses")
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String description;
    private  Integer credits;
    @Enumerated(EnumType.ORDINAL)
    private CourseStatus status;

//    @OneToMany(mappedBy = "department")
//    private List<Student> students = new ArrayList<>();

}
