module com.example.fuss {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.fuss to javafx.fxml;
    exports com.example.fuss;
}