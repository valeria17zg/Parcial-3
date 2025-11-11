module com.example.bancouq_proyectofinal {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;

    requires javafx.base;



    opens com.example.bancouq_proyectofinal to javafx.fxml;
    exports com.example.bancouq_proyectofinal;
    exports Controllers;
    opens Controllers to javafx.fxml;
    opens Models to javafx.base;
}