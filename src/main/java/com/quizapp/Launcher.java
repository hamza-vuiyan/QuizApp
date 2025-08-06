package com.quizapp;

import com.quizapp.database.DatabaseManager;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Simple launcher for the Quiz App without module system
 */
public class Launcher {
    
    public static void main(String[] args) {
        // Launch the JavaFX application
        Application.launch(QuizApp.class, args);
    }
    
    public static class QuizApp extends Application {
        @Override
        public void start(Stage primaryStage) throws IOException {
            try {
                // Test database connection first
                DatabaseManager dbManager = DatabaseManager.getInstance();
                System.out.println("Testing database connection...");
                
                if (!dbManager.testConnection()) {
                    System.err.println("Failed to connect to database. Please check your connection.");
                    System.exit(1);
                }
                
                // Initialize database
                dbManager.initializeDatabase();
                System.out.println("Database initialized successfully!");
                
                // Load the welcome page FXML
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/quizapp/fxml/welcome.fxml"));
                Parent root = loader.load();
                
                // Set up the scene and stage
                Scene scene = new Scene(root, 900, 700);
                scene.getStylesheets().add(getClass().getResource("/com/quizapp/css/style.css").toExternalForm());
                
                primaryStage.setTitle("Quiz App - MySQL Edition");
                primaryStage.setScene(scene);
                primaryStage.setResizable(true);
                primaryStage.setMinWidth(800);
                primaryStage.setMinHeight(600);
                primaryStage.show();
                
                System.out.println("Application started successfully!");
                
            } catch (Exception e) {
                System.err.println("Error starting application: " + e.getMessage());
                e.printStackTrace();
                System.exit(1);
            }
        }
    }
}