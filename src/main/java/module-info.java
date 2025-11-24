module com.example.crudcurso {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.example.crudcurso to javafx.fxml;

    opens com.example.crudcurso.controller to javafx.fxml;

    opens com.example.crudcurso.model to javafx.base;

    exports com.example.crudcurso;

    //exports com.example.crudcurso to javafx.graphics;
}