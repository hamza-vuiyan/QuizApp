package com.quizapp.controller;

import com.quizapp.model.Student;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Controller for the result page
 */
public class ResultController {

    @FXML
    private Label studentNameLabel;

    @FXML
    private Label scoreLabel;

    @FXML
    private Label percentageLabel;

    @FXML
    private Label messageLabel;

    @FXML
    private Button restartButton;

    @FXML
    private Button exitButton;

    public void setResults(Student student, int score, int totalQuestions) {
        studentNameLabel.setText("Student: " + student.getName() + " (ID: " + student.getStudentId() + ")");
        
        // Calculate maximum possible score (46 points per question)
        int maxScore = totalQuestions * 46;
        int correctAnswers = score / 46;
        
        scoreLabel.setText("Score: " + score + " / " + maxScore + " points");
        
        // Show correct answers out of total questions
        Label correctAnswersLabel = new Label();
        correctAnswersLabel.setText("Correct Answers: " + correctAnswers + " / " + totalQuestions);
        
        double percentage = (double) score / maxScore * 100;
        percentageLabel.setText(String.format("Percentage: %.1f%%", percentage));
        
        // Set message based on percentage
        String message;
        if (percentage >= 80) {
            message = "Excellent! Great job!";
            messageLabel.setStyle("-fx-text-fill: #28a745;");
        } else if (percentage >= 60) {
            message = "Good work! Keep it up!";
            messageLabel.setStyle("-fx-text-fill: #ffc107;");
        } else {
            message = "Keep studying and try again!";
            messageLabel.setStyle("-fx-text-fill: #dc3545;");
        }
        messageLabel.setText(message);
    }

    @FXML
    private void handleRestart() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/quizapp/fxml/welcome.fxml"));
            Parent root = loader.load();
            
            Scene scene = new Scene(root, 900, 700);
            scene.getStylesheets().add(getClass().getResource("/com/quizapp/css/style.css").toExternalForm());
            
            Stage stage = (Stage) restartButton.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Quiz App");
            stage.setResizable(true);
            stage.setMinWidth(800);
            stage.setMinHeight(600);
            
        } catch (IOException e) {
            System.err.println("Error loading welcome page: " + e.getMessage());
        }
    }

    @FXML
    private void handleExit() {
        Stage stage = (Stage) exitButton.getScene().getWindow();
        stage.close();
    }
}
