package com.example.Hibernate.repo;

import com.example.Hibernate.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Integer> {

    @Query(name = "Student.getStudentsWithCourses")
    List<Student> getStudentsWithCourses();

}
