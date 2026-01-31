package com.example.Hibernate.ui;

import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.router.Route;
import org.springframework.beans.factory.annotation.Autowired;

@Route("")
public class MainView extends VerticalLayout {

    private final StudentView studentView;
    private final CourseView courseView;

    @Autowired
    public MainView(StudentView studentView,
                    CourseView courseView) {

        this.studentView = studentView;
        this.courseView = courseView;

        Tab studentTab = new Tab("Add Students");
        Tab courseTab = new Tab("Add Courses");

        Tabs tabs = new Tabs(studentTab, courseTab);

        HorizontalLayout content = new HorizontalLayout();
        content.setSizeFull();

        tabs.addSelectedChangeListener(event -> {
            content.removeAll();

            if (event.getSelectedTab() == studentTab) {
                content.add(this.studentView);
            }
//            else {
//                content.add(this.courseView);
//            }
        });

        add(tabs, content);

        // default tab
        content.add(studentView);
    }
}
