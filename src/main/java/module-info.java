module com.example.maintence_management {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;
    requires javafx.swing;
    requires javafx.base;
    requires javafx.graphics;
    requires org.controlsfx.controls;

    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires eu.hansolo.tilesfx;

    opens com.example.maintence_management to javafx.fxml;
    exports com.example.maintence_management;
}
