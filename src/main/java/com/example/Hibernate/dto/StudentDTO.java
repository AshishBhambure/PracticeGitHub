package com.example.Hibernate.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class StudentDTO {
    private int studentId;
    private String name;

    @Override
    public String toString() {
        return "StudentDTO{" +
                "name='" + name + '\'' +
                ", studentId=" + studentId +
                ", courses=" + courses +
                '}';
    }

    private List<CourseDTO> courses;
}
