package com.quizapp.controller;

import com.quizapp.model.Student;
import com.quizapp.service.QuizService;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Controller for the welcome page
 */
public class WelcomeController {

    @FXML
    private TextField studentIdField;

    @FXML
    private Button loginButton;

    private final QuizService quizService;

    public WelcomeController() {
        this.quizService = new QuizService();
    }

    @FXML
    private void initialize() {
        // Add enter key listener to student ID field
        studentIdField.setOnAction(event -> handleLogin());
    }

    @FXML
    private void handleLogin() {
        String studentId = studentIdField.getText();
        
        if (studentId == null || studentId.trim().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Input Required", "Please enter your Student ID.");
            return;
        }

        Student student = quizService.authenticateStudent(studentId);
        
        if (student == null) {
            showAlert(Alert.AlertType.ERROR, "Invalid Student ID", 
                     "Student ID not found. Please check your ID and try again.");
            studentIdField.clear();
            return;
        }

        // Student authenticated successfully, navigate to quiz page
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/quizapp/fxml/quiz.fxml"));
            Parent root = loader.load();
            
            // Pass student data to quiz controller
            QuizController quizController = loader.getController();
            quizController.setStudent(student);
            
            Scene scene = new Scene(root, 900, 700);
            scene.getStylesheets().add(getClass().getResource("/com/quizapp/css/style.css").toExternalForm());
            
            Stage stage = (Stage) loginButton.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Quiz App - Quiz");
            stage.setResizable(true);
            stage.setMinWidth(800);
            stage.setMinHeight(600);
            
        } catch (IOException e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Failed to load quiz page: " + e.getMessage());
        }
    }

    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
