package com.example.demo;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;

import java.util.ArrayList;
import java.util.List;

@Route("")
public class StudentView extends VerticalLayout {

    private final List<Student> students = new ArrayList<>();
    private final Grid<Student> grid = new Grid<>(Student.class);

    private final TextField nameField = new TextField("Name");
    private final TextField emailField = new TextField("Email");
    private final TextField groupNumberField = new TextField("Group Number");

    private long nextId = 1;

    public StudentView() {
        grid.setColumns("id", "name", "email", "groupNumber");
        grid.setItems(students);
        grid.setSelectionMode(Grid.SelectionMode.SINGLE);

        Button addButton = new Button("Add student", event -> {
            String name = nameField.getValue().trim();
            String email = emailField.getValue().trim();
            String groupNumber = groupNumberField.getValue().trim();

            if (name.isEmpty() || email.isEmpty() || groupNumber.isEmpty()) {
                return;
            }

            students.add(new Student(nextId++, name, email, groupNumber));
            refreshGrid();
            clearFields();
        });

        Button loadButton = new Button("Load selected", event -> {
            Student selected = grid.asSingleSelect().getValue();

            if (selected != null) {
                nameField.setValue(selected.getName());
                emailField.setValue(selected.getEmail());
                groupNumberField.setValue(
                    selected.getGroupNumber() != null ? selected.getGroupNumber() : ""
                );
            }
        });

        Button updateButton = new Button("Update selected", event -> {
            Student selected = grid.asSingleSelect().getValue();

            if (selected == null) {
                return;
            }

            String name = nameField.getValue().trim();
            String email = emailField.getValue().trim();
            String groupNumber = groupNumberField.getValue().trim();

            if (name.isEmpty() || email.isEmpty() || groupNumber.isEmpty()) {
                return;
            }

            selected.setName(name);
            selected.setEmail(email);
            selected.setGroupNumber(groupNumber);

            refreshGrid();
            clearFields();
        });

        Button deleteButton = new Button("Delete selected", event -> {
            Student selected = grid.asSingleSelect().getValue();

            if (selected != null) {
                students.remove(selected);
                refreshGrid();
                clearFields();
            }
        });

        add(
            new H1("Student Management"),
            nameField,
            emailField,
            groupNumberField,
            addButton,
            loadButton,
            updateButton,
            deleteButton,
            grid
        );
    }

    private void refreshGrid() {
        grid.setItems(students);
    }

    private void clearFields() {
        nameField.clear();
        emailField.clear();
        groupNumberField.clear();
    }
}
