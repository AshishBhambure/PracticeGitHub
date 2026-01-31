package com.example.Hibernate.ui;

import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.TabSheet;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.spring.annotation.SpringComponent;
import com.vaadin.flow.spring.annotation.UIScope;

@Route("/tabsheets")
@UIScope
@SpringComponent
public class TabSheetsView extends VerticalLayout {

    public TabSheetsView() {

        // Heading
        H3 h3 = new H3("TabSheet Practice");


        TabSheet tabSheet = new TabSheet();
        



        // -------- TAB 1 --------
        VerticalLayout tab1Layout = new VerticalLayout();
        tab1Layout.add(new Paragraph("This is content of TAB 1"));
        tab1Layout.add(new Paragraph("You can put any components here"));

        tabSheet.add("Tab One", tab1Layout);

        // -------- TAB 2 --------
        VerticalLayout tab2Layout = new VerticalLayout();
        tab2Layout.add(new Paragraph("Welcome to TAB 2"));
        tab2Layout.add(new Paragraph("Forms, grids, buttons can go here"));

        tabSheet.add("Tab Two", tab2Layout);

        // -------- TAB 3 --------
        VerticalLayout tab3Layout = new VerticalLayout();
        tab3Layout.add(new Paragraph("This is TAB 3 content"));

        tabSheet.add("Tab Three", tab3Layout);

        // Add everything to the main layout
        add(h3, tabSheet);
    }
}
