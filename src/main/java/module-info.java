module com.example.ukol {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.ukol to javafx.fxml;
    exports com.example.ukol;
}