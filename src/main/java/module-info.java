module com.quizapp {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires javafx.base;
    requires java.sql;
    requires java.desktop;

    opens com.quizapp to javafx.fxml;
    opens com.quizapp.controller to javafx.fxml;
    opens com.quizapp.model to javafx.base;

    exports com.quizapp;
    exports com.quizapp.controller;
    exports com.quizapp.model;
}
