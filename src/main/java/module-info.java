module com.example.cleanversion {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.cleanversion to javafx.fxml;
    exports com.example.cleanversion;
}