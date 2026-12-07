module com.example.proyectopizzeria {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires java.sql;
    requires static lombok;


    opens com.example.proyectopizzeria to javafx.fxml;
    opens com.example.proyectopizzeria.controllers to javafx.fxml;
    opens com.example.proyectopizzeria.entity to javafx.base;
    exports com.example.proyectopizzeria;
}