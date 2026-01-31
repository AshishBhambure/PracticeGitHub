package com.example.Hibernate.controllers;

import com.example.Hibernate.services.StudentCourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/courses")
public class CourseController {
    @Autowired
    StudentCourseService courseService;
    @PostMapping("/add")
    public void addBulck(){
        courseService.addCourse();
    }
}
