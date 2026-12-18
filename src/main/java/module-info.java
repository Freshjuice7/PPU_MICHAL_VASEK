module com.example.ppu_michal_vasek {
    requires javafx.controls;
    requires javafx.fxml;
    requires jdk.jfr;


    opens com.example.ppu_michal_vasek to javafx.fxml;
    exports com.example.ppu_michal_vasek;
}