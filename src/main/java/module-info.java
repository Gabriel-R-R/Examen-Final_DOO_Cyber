module com.example.cyber {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.example.cyber to javafx.fxml;
    opens com.example.cyber.Controller to javafx.fxml;
    exports com.example.cyber;
}