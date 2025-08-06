package com.quizapp;

import com.quizapp.database.DatabaseManager;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Main JavaFX Application class for Quiz App
 */
public class QuizApplication extends Application {

    @Override
    public void start(Stage primaryStage) throws IOException {
        // Test database connection first
        DatabaseManager dbManager = DatabaseManager.getInstance();
        if (!dbManager.testConnection()) {
            System.err.println("Failed to connect to database. Please check your connection.");
            System.exit(1);
        }
        
        // Initialize database
        dbManager.initializeDatabase();
        
        // Load the welcome page FXML
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/quizapp/fxml/welcome.fxml"));
        Parent root = loader.load();
        
        // Set up the scene and stage
        Scene scene = new Scene(root, 900, 700);
        scene.getStylesheets().add(getClass().getResource("/com/quizapp/css/style.css").toExternalForm());
        
        primaryStage.setTitle("Quiz App");
        primaryStage.setScene(scene);
        primaryStage.setResizable(true);
        primaryStage.setMinWidth(800);
        primaryStage.setMinHeight(600);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
