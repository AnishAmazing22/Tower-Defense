module com.example.tower_defense {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;

    opens com.example.tower_defense to javafx.fxml;
    exports com.example.tower_defense;
}