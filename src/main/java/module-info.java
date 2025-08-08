module com.github.boudaoud20.todoapp {
    requires javafx.controls;
    requires javafx.fxml;
    requires MaterialFX;

    opens com.github.boudaoud20.todoapp.controllers to javafx.fxml;
    exports com.github.boudaoud20.todoapp;
}