module csi.example.demo {
    requires javafx.controls;
    requires javafx.fxml;


    opens csi.example.demo to javafx.fxml;
    exports csi.example.demo;
}