package com.example.Hibernate.controllers;

import com.example.Hibernate.Entity.Student;
import com.example.Hibernate.dto.StudentDTO;
import com.example.Hibernate.services.StudentCourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    StudentCourseService studentService;
//    @PostMapping("/add/{student}")
//    public void addStudent(@PathVariable Student student){
//        System.out.println("Student Recived " + student);
//
//    }
    @PostMapping("/add")
    public List<StudentDTO> addBulck(){
        System.out.println(" Entered Add Bulk ");
        List<StudentDTO> students = studentService.addStudent();
        return students;

    }
    @PostMapping("/assign-courses")
    public String assignCourses() {
        studentService.assignCoursesToStudents();
        return "Courses assigned successfully";
    }
    @GetMapping("/get-studentsWithCourses")
    private void fetchStudentsWithCourses(){
        studentService.getStudentsWithCourses();

    }

    @GetMapping("/with-courses")
    public List<StudentDTO> getStudentsWithCourses() {
        return studentService.getStudentsWithCourses();
    }

}
