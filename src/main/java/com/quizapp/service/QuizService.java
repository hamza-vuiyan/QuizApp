package com.quizapp.service;

import com.quizapp.database.DatabaseManager;
import com.quizapp.model.Question;
import com.quizapp.model.Student;

import java.util.List;

/**
 * Service layer for quiz operations
 */
public class QuizService {
    private final DatabaseManager databaseManager;

    public QuizService() {
        this.databaseManager = DatabaseManager.getInstance();
    }

    /**
     * Authenticate student by ID
     */
    public Student authenticateStudent(String studentId) {
        if (studentId == null || studentId.trim().isEmpty()) {
            return null;
        }
        return databaseManager.getStudentById(studentId.trim());
    }

    /**
     * Get all quiz questions
     */
    public List<Question> getQuizQuestions() {
        return databaseManager.getAllQuestions();
    }

    /**
     * Calculate score based on answers
     * Each correct answer is worth 46 points
     */
    public int calculateScore(List<Question> questions, List<String> answers) {
        if (questions == null || answers == null || questions.size() != answers.size()) {
            return 0;
        }

        int correctAnswers = 0;
        for (int i = 0; i < questions.size(); i++) {
            if (questions.get(i).getCorrectAnswer().equals(answers.get(i))) {
                correctAnswers++;
            }
        }
        
        // Each correct answer is worth 46 points
        return correctAnswers * 46;
    }

    /**
     * Save quiz result to database
     */
    public void saveQuizResult(String studentId, int score) {
        databaseManager.updateStudentScore(studentId, score);
    }
}
