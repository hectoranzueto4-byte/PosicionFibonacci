module com.yazidsystems.posicionfibonacci {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.yazidsystems.posicionfibonacci to javafx.fxml;
    exports com.yazidsystems.posicionfibonacci;
    exports com.yazidsystems.posicionfibonacci.controller;
    opens com.yazidsystems.posicionfibonacci.controller to javafx.fxml;
}