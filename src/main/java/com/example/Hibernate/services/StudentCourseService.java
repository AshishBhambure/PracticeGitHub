package com.example.Hibernate.services;

import com.example.Hibernate.Entity.Course;
import com.example.Hibernate.Entity.Student;
import com.example.Hibernate.dto.CourseDTO;
import com.example.Hibernate.dto.StudentDTO;
import com.example.Hibernate.repo.CourseRepository;
import com.example.Hibernate.repo.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

@Service
public class StudentCourseService {
    @Autowired
    StudentRepository studentRepository;
    @Autowired
    CourseRepository courseRepository;

    public List<StudentDTO> addStudent(){
        for(int i = 0;i<10;i++)
        {
            System.out.println("Adding + "+ i);
            Student s = new Student();
            s.setName("student - " + i);
            studentRepository.save(s);
        }

        List<Student> students = studentRepository.findAll();
        return students.stream()
                .map(student -> new StudentDTO(
                        student.getStudentId(),
                        student.getName(),
                        student.getCourses().stream().map(course ->
                                new CourseDTO(course.getCourseId(),course.getCourseName(),course.getCredits())
                                ).collect(Collectors.toList())
                )).collect(Collectors.toList());
//        return students;

    }

    public List<StudentDTO> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(s -> new StudentDTO(
                        s.getStudentId(),
                        s.getName(),
                        List.of()
                ))
                .toList();
    }

    public void addSingleStudent(String name) {
        Student s = new Student();
        s.setName(name);
        studentRepository.save(s);
    }

    public void addCourse()
    {
        for(int i = 0;i<10;i++)
        {
            Course course = new Course();
            course.setCourseName("Course - "  + i);
            course.setCredits(i);
            courseRepository.save(course);
        }
    }
    public void assignCoursesToStudents() {

        // -------- Student 1 → courses 1,4,5 --------
        Student s1 = studentRepository.findById(1)
                .orElseThrow(() -> new RuntimeException("Student 1 not found"));

        Course c1 = courseRepository.findById(1).orElseThrow();
        Course c4 = courseRepository.findById(4).orElseThrow();
        Course c5 = courseRepository.findById(5).orElseThrow();

        s1.addCourse(c1);
        s1.addCourse(c4);
        s1.addCourse(c5);

        studentRepository.save(s1); // IMPORTANT

        // -------- Student 2 → random courses except 4 --------
        Student s2 = studentRepository.findById(2)
                .orElseThrow(() -> new RuntimeException("Student 2 not found"));

        List<Course> availableCourses =
                courseRepository.findCoursesExcept(4);

        Collections.shuffle(availableCourses);

        s2.addCourse(availableCourses.get(0));
        s2.addCourse(availableCourses.get(1));

        studentRepository.save(s2);
    }

//    public void getStudentsWithCourses()
//    {
//        List<Student> studentsWithCourses = studentRepository.getStudentsWithCourses();
//        System.out.println(studentsWithCourses);
//    }

    public List<StudentDTO> getStudentsWithCourses() {

        List<Student> students =
                studentRepository.getStudentsWithCourses();

//        System.out.println("Students Printing Started ");
//        System.out.println("Students Rcecived From DB :: " + students);
//
//        System.out.println("Students Printing Complete");

        List<StudentDTO> studentDTO = students.stream()
                .map(student -> new StudentDTO(
                        student.getStudentId(),
                        student.getName(),
                        student.getCourses().stream()
                                .map(course -> new CourseDTO(
                                        course.getCourseId(),
                                        course.getCourseName(),
                                        course.getCredits()
                                ))
                                .collect(Collectors.toList())
                ))
                .collect(Collectors.toList());

        System.out.println(studentDTO);
        System.out.println("Printing singly : ");
        for(StudentDTO student : studentDTO){
            System.out.println(student);
        }
        System.out.println("Printing DOne");
        return studentDTO;

    }
}
