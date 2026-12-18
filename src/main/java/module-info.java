module com.example.ppu_michal_vasek {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.ppu_michal_vasek to javafx.fxml;
    exports com.example.ppu_michal_vasek;
}