module com.example.hangman {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires java.sql;

    opens com.example.hangman to javafx.fxml;
    opens com.example.hangman.controller to javafx.fxml;
    opens com.example.hangman.model to javafx.base;

    exports com.example.hangman;
    exports com.example.hangman.controller;
    exports com.example.hangman.model;
}