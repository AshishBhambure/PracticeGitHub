package com.example.Hibernate.repo;

import com.example.Hibernate.Entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Integer> {

    // HQL
    @Query("FROM Course c WHERE c.courseId <> :excludedId")
    List<Course> findCoursesExcept(int excludedId);
}
