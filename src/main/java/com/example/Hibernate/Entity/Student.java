package com.example.Hibernate.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "students")
@NamedQueries({
        @NamedQuery(name = "Student.getStudentsWithCourses", query = "SELECT DISTINCT s FROM Student s JOIN FETCH s.courses")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Student {



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "student_id")
    private int studentId;

    @Override
    public String toString() {
        System.out.println("Inside Students ToString()");
        return "Student{" +
                "studentId=" + studentId +
                ", name='" + name + '\'' +
                ", courses=" + courses +
                '}';
    }

    @Column(name = "name")
    private String name;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "student_course",
            joinColumns = @JoinColumn(name = "student_id"),
            inverseJoinColumns = @JoinColumn(name = "course_id")
    )
    private List<Course> courses = new ArrayList<>();

    // helper method (IMPORTANT)
    public void addCourse(Course course) {
        this.courses.add(course);
        course.getStudents().add(this);
    }
}
