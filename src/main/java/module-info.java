module org.example.hw9 {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.hw9 to javafx.fxml;
    exports org.example.hw9;
}