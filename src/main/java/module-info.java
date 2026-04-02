module com.example.studentmanager1 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.studentmanager1 to javafx.fxml;
    exports com.example.studentmanager1;
}