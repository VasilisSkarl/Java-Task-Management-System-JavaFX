module com.example {
    requires javafx.controls; // Απαιτεί το module javafx.controls
    requires javafx.fxml; // Απαιτεί το module javafx.fxml
    requires org.apache.poi.poi; // Απαιτεί το module org.apache.poi.poi
    requires org.apache.poi.ooxml; // Απαιτεί το module org.apache.poi.ooxml
    
    // Ανοίγει το πακέτο com.example στο javafx.fxml
    opens com.example to javafx.fxml;
    // Εξάγει το πακέτο com.example
    exports com.example;
}