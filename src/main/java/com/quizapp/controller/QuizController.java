package com.quizapp.controller;

import com.quizapp.model.Question;
import com.quizapp.model.Student;
import com.quizapp.service.QuizService;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Controller for the quiz page
 */
public class QuizController {

    @FXML
    private Label welcomeLabel;

    @FXML
    private Label questionNumberLabel;

    @FXML
    private Label questionLabel;

    @FXML
    private RadioButton optionA;

    @FXML
    private RadioButton optionB;

    @FXML
    private RadioButton optionC;

    @FXML
    private RadioButton optionD;

    @FXML
    private ToggleGroup answersGroup;

    @FXML
    private Button nextButton;

    @FXML
    private Button submitButton;

    private final QuizService quizService;
    private Student currentStudent;
    private List<Question> questions;
    private List<String> answers;
    private int currentQuestionIndex = 0;

    public QuizController() {
        this.quizService = new QuizService();
        this.answers = new ArrayList<>();
    }

    @FXML
    private void initialize() {
        // Initialize toggle group if not set in FXML
        if (answersGroup == null) {
            answersGroup = new ToggleGroup();
            optionA.setToggleGroup(answersGroup);
            optionB.setToggleGroup(answersGroup);
            optionC.setToggleGroup(answersGroup);
            optionD.setToggleGroup(answersGroup);
        }
        
        submitButton.setVisible(false);
    }

    public void setStudent(Student student) {
        this.currentStudent = student;
        welcomeLabel.setText("Welcome, " + student.getName() + " (ID: " + student.getStudentId() + ")");
        
        // Load questions and start quiz
        loadQuestions();
        displayCurrentQuestion();
    }

    private void loadQuestions() {
        questions = quizService.getQuizQuestions();
        // Initialize answers list with empty strings
        for (int i = 0; i < questions.size(); i++) {
            answers.add("");
        }
    }

    private void displayCurrentQuestion() {
        if (questions == null || currentQuestionIndex >= questions.size()) {
            return;
        }

        Question currentQuestion = questions.get(currentQuestionIndex);
        
        questionNumberLabel.setText("Question " + (currentQuestionIndex + 1) + " of " + questions.size());
        questionLabel.setText(currentQuestion.getQuestionText());
        
        optionA.setText("A. " + currentQuestion.getOptionA());
        optionB.setText("B. " + currentQuestion.getOptionB());
        optionC.setText("C. " + currentQuestion.getOptionC());
        optionD.setText("D. " + currentQuestion.getOptionD());
        
        // Clear selection
        answersGroup.selectToggle(null);
        
        // Restore previous selection if exists
        String previousAnswer = answers.get(currentQuestionIndex);
        if (!previousAnswer.isEmpty()) {
            switch (previousAnswer) {
                case "A" -> optionA.setSelected(true);
                case "B" -> optionB.setSelected(true);
                case "C" -> optionC.setSelected(true);
                case "D" -> optionD.setSelected(true);
            }
        }
        
        // Update button visibility
        if (currentQuestionIndex == questions.size() - 1) {
            nextButton.setVisible(false);
            submitButton.setVisible(true);
        } else {
            nextButton.setVisible(true);
            submitButton.setVisible(false);
        }
    }

    @FXML
    private void handleNext() {
        if (!saveCurrentAnswer()) {
            showAlert(Alert.AlertType.WARNING, "Selection Required", 
                     "Please select an answer before proceeding.");
            return;
        }

        currentQuestionIndex++;
        displayCurrentQuestion();
    }

    @FXML
    private void handleSubmit() {
        if (!saveCurrentAnswer()) {
            showAlert(Alert.AlertType.WARNING, "Selection Required", 
                     "Please select an answer before submitting.");
            return;
        }

        // Calculate score and save result
        int score = quizService.calculateScore(questions, answers);
        quizService.saveQuizResult(currentStudent.getStudentId(), score);
        
        // Show result and navigate to result page
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/quizapp/fxml/result.fxml"));
            Parent root = loader.load();
            
            // Pass data to result controller
            ResultController resultController = loader.getController();
            resultController.setResults(currentStudent, score, questions.size());
            
            Scene scene = new Scene(root, 900, 700);
            scene.getStylesheets().add(getClass().getResource("/com/quizapp/css/style.css").toExternalForm());
            
            Stage stage = (Stage) submitButton.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Quiz App - Results");
            stage.setResizable(true);
            stage.setMinWidth(800);
            stage.setMinHeight(600);
            
        } catch (IOException e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Failed to load result page: " + e.getMessage());
        }
    }

    private boolean saveCurrentAnswer() {
        RadioButton selectedOption = (RadioButton) answersGroup.getSelectedToggle();
        if (selectedOption == null) {
            return false;
        }

        String answer = "";
        if (selectedOption == optionA) answer = "A";
        else if (selectedOption == optionB) answer = "B";
        else if (selectedOption == optionC) answer = "C";
        else if (selectedOption == optionD) answer = "D";

        answers.set(currentQuestionIndex, answer);
        return true;
    }

    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
