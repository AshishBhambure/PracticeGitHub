package com.example.Hibernate.ui;

import com.example.Hibernate.dto.StudentDTO;
import com.example.Hibernate.services.StudentCourseService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.spring.annotation.SpringComponent;
import com.vaadin.flow.spring.annotation.UIScope;

import java.util.List;

@SpringComponent
@UIScope
public class StudentView extends VerticalLayout {

    private final StudentCourseService service;
    private final Grid<StudentDTO> grid;



    public StudentView(StudentCourseService service) {
        this.service = service;

        setPadding(true);
        setSpacing(true);

        H3 title = new H3("Students");

        // ---- ADD BUTTON ----
        Button addButton = new Button("Add 10 Students");

        // ---- GRID ----
        grid = new Grid<>(StudentDTO.class, false);
        grid.addColumn(StudentDTO::getStudentId)
                .setHeader("ID")
                .setAutoWidth(true);

        grid.addColumn(StudentDTO::getName)
                .setHeader("Name")
                .setAutoWidth(true)
        ;

        grid.setWidthFull();

        // ---- BUTTON ACTION ----
        addButton.addClickListener(e -> {
            List<StudentDTO> students = service.addStudent(); // ✔ CORRECT
            grid.setItems(students);                          // ✔ DIRECT DISPLAY
        });

        add(title, addButton, grid);
    }
}
