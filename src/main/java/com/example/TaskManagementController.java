package com.example;

import java.io.File;
import java.io.IOException;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;

public class TaskManagementController {

    @FXML
    private TableView<Project> projectTable;
    @FXML
    private TableColumn<Project, String> nameColumn;
    @FXML
    private TableColumn<Project, String> descriptionColumn;
    @FXML
    private TableColumn<Project, String> startDateColumn;
    @FXML
    private TableColumn<Project, String> endDateColumn;

    private ObservableList<Project> projectData = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        // Αρχικοποίηση των στηλών του πίνακα
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        descriptionColumn.setCellValueFactory(new PropertyValueFactory<>("description"));
        startDateColumn.setCellValueFactory(new PropertyValueFactory<>("startDate"));
        endDateColumn.setCellValueFactory(new PropertyValueFactory<>("endDate"));

        // Κάνουμε τις στήλες επεξεργάσιμες
        projectTable.setEditable(true);
        nameColumn.setCellFactory(TextFieldTableCell.forTableColumn());
        descriptionColumn.setCellFactory(TextFieldTableCell.forTableColumn());
        startDateColumn.setCellFactory(TextFieldTableCell.forTableColumn());
        endDateColumn.setCellFactory(TextFieldTableCell.forTableColumn());

        // Ορίζουμε τα δεδομένα του πίνακα
        projectTable.setItems(projectData);

        // Διαχείριση της επεξεργασίας των κελιών
        nameColumn.setOnEditCommit(event -> {
            Project project = event.getRowValue();
            project.setName(event.getNewValue());
        });

        descriptionColumn.setOnEditCommit(event -> {
            Project project = event.getRowValue();
            project.setDescription(event.getNewValue());
        });

        startDateColumn.setOnEditCommit(event -> {
            Project project = event.getRowValue();
            project.setStartDate(event.getNewValue());
        });

        endDateColumn.setOnEditCommit(event -> {
            Project project = event.getRowValue();
            project.setEndDate(event.getNewValue());
        });
    }

    @FXML
    private void addProject() {
        // Προσθήκη νέου έργου
        projectData.add(new Project("New Project", "New Description", "2024-05-01", "2024-06-30"));
    }

    @FXML
    private void exportProjectsToExcel() {
        try {
            // Δημιουργία μοναδικού ονόματος αρχείου
            String fileName = generateUniqueFileName("Task Management", "xlsx");

            // Εξαγωγή δεδομένων σε αρχείο Excel
            ExcelUtils.writeProjectsToExcel(fileName, projectData);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void backToMain() throws IOException {
        //Επιστροφή στην κύρια οθόνη
        App.setRoot("main");
    }

    // Μέθοδος για τη δημιουργία μοναδικού ονόματος αρχείου
    private String generateUniqueFileName(String baseName, String extension) {
        int counter = 0;
        String fileName = baseName + "." + extension;
        while (new File(fileName).exists()) {
            counter++;
            fileName = baseName + counter + "." + extension;
        }
        return fileName;
    }
}