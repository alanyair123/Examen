module com.example.examenav {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires java.desktop;

    opens com.example.examenav to javafx.fxml;
    exports com.example.examenav;
}