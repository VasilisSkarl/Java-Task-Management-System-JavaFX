package com.example;

import java.io.IOException;

import javafx.fxml.FXML;

public class MainController {

    @FXML
    private void openTaskManagement() throws IOException {
        // Άνοιγμα της οθόνης διαχείρισης εργασιών
        App.setRoot("task_management");
    }
}