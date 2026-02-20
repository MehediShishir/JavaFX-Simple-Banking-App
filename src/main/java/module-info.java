module com.example.projectbanking {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.example.projectbanking to javafx.fxml;
    exports com.example.projectbanking;
}