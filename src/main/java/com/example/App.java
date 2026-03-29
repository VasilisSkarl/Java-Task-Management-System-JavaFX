package com.example;

import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    private static Scene scene;

    @Override
    public void start(@SuppressWarnings("exports") Stage stage) throws IOException {
        // Φόρτωση της κύριας σκηνής από το αρχείο FXML
        scene = new Scene(loadFXML("main"), 640, 480);
        stage.setScene(scene);
        stage.setTitle("Task Management System");
        stage.show();
    }

    static void setRoot(String fxml) throws IOException {
        // Αλλαγή της ρίζας της σκηνής
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        // Φόρτωση του FXML αρχείου
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        // Εκκίνηση της εφαρμογής
        launch();
    }
}