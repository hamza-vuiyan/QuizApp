package com.quizapp.database;

import com.quizapp.model.Question;
import com.quizapp.model.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Database manager for handling MySQL database operations
 */
public class DatabaseManager {
    private static DatabaseManager instance;

    private DatabaseManager() {}

    public static DatabaseManager getInstance() {
        if (instance == null) {
            instance = new DatabaseManager();
        }
        return instance;
    }

    /**
     * Initialize the database and create tables if they don't exist
     */
    public void initializeDatabase() {
        try (Connection connection = DriverManager.getConnection(
                DatabaseConfig.FULL_URL, DatabaseConfig.USER, DatabaseConfig.PASSWORD)) {
            createTables(connection);
            insertInitialData(connection);
        } catch (SQLException e) {
            System.err.println("Error initializing database: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void createTables(Connection connection) throws SQLException {
        // Drop existing tables to ensure clean schema
        try (Statement statement = connection.createStatement()) {
            statement.execute("DROP TABLE IF EXISTS students");
            statement.execute("DROP TABLE IF EXISTS questions");
        }
        
        // Create students table
        String createStudentsTable = """
            CREATE TABLE students (
                student_id VARCHAR(20) PRIMARY KEY,
                name VARCHAR(100) NOT NULL,
                score INT DEFAULT 0
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8
        """;

        // Create questions table
        String createQuestionsTable = """
            CREATE TABLE questions (
                id INT AUTO_INCREMENT PRIMARY KEY,
                question_text TEXT NOT NULL,
                option_a VARCHAR(255) NOT NULL,
                option_b VARCHAR(255) NOT NULL,
                option_c VARCHAR(255) NOT NULL,
                option_d VARCHAR(255) NOT NULL,
                correct_answer VARCHAR(1) NOT NULL
            ) ENGINE=InnoDB DEFAULT CHARSET=utf8
        """;

        try (Statement statement = connection.createStatement()) {
            statement.execute(createStudentsTable);
            statement.execute(createQuestionsTable);
        }
    }

    private void insertInitialData(Connection connection) throws SQLException {
        // Insert sample students
        insertStudent(connection, new Student("IT22012", "রহিম আহমেদ"));
        insertStudent(connection, new Student("IT22013", "ফাতেমা খাতুন"));
        insertStudent(connection, new Student("IT22014", "করিম উদ্দিন"));
        insertStudent(connection, new Student("IT22015", "সালমা বেগম"));
        
        // Insert Bengali grammar questions
        insertQuestion(connection, new Question(
            "'বাংলা' শব্দটি কোন ভাষা থেকে এসেছে?",
            "সংস্কৃত", "ফার্সি", "আরবি", "তুর্কি", "A"
        ));
        insertQuestion(connection, new Question(
            "বাংলা ভাষায় মোট স্বরবর্ণ কতটি?",
            "৯টি", "১০টি", "১১টি", "১২টি", "C"
        ));
    }
    
    private void clearExistingData(Connection connection) throws SQLException {
        try (Statement statement = connection.createStatement()) {
            statement.execute("DELETE FROM students");
            statement.execute("DELETE FROM questions");
        }
    }

    private void insertStudent(Connection connection, Student student) throws SQLException {
        String sql = "INSERT INTO students (student_id, name, score) VALUES (?, ?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, student.getStudentId());
            pstmt.setString(2, student.getName());
            pstmt.setInt(3, student.getScore());
            pstmt.executeUpdate();
        }
    }

    private void insertQuestion(Connection connection, Question question) throws SQLException {
        String sql = """
            INSERT INTO questions (question_text, option_a, option_b, option_c, option_d, correct_answer) 
            VALUES (?, ?, ?, ?, ?, ?)
        """;
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, question.getQuestionText());
            pstmt.setString(2, question.getOptionA());
            pstmt.setString(3, question.getOptionB());
            pstmt.setString(4, question.getOptionC());
            pstmt.setString(5, question.getOptionD());
            pstmt.setString(6, question.getCorrectAnswer());
            pstmt.executeUpdate();
        }
    }

    /**
     * Validate if a student ID exists in the database
     */
    public Student getStudentById(String studentId) {
        String sql = "SELECT * FROM students WHERE student_id = ?";
        try (Connection connection = DriverManager.getConnection(
                DatabaseConfig.FULL_URL, DatabaseConfig.USER, DatabaseConfig.PASSWORD);
             PreparedStatement pstmt = connection.prepareStatement(sql)) {
            
            pstmt.setString(1, studentId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Student student = new Student();
                    student.setStudentId(rs.getString("student_id"));
                    student.setName(rs.getString("name"));
                    student.setScore(rs.getInt("score"));
                    return student;
                }
            }
        } catch (SQLException e) {
            System.err.println("Error getting student: " + e.getMessage());
        }
        return null;
    }

    /**
     * Get all questions from the database
     */
    public List<Question> getAllQuestions() {
        List<Question> questions = new ArrayList<>();
        String sql = "SELECT * FROM questions";
        
        try (Connection connection = DriverManager.getConnection(
                DatabaseConfig.FULL_URL, DatabaseConfig.USER, DatabaseConfig.PASSWORD);
             Statement statement = connection.createStatement();
             ResultSet rs = statement.executeQuery(sql)) {
            
            while (rs.next()) {
                Question question = new Question();
                question.setId(rs.getInt("id"));
                question.setQuestionText(rs.getString("question_text"));
                question.setOptionA(rs.getString("option_a"));
                question.setOptionB(rs.getString("option_b"));
                question.setOptionC(rs.getString("option_c"));
                question.setOptionD(rs.getString("option_d"));
                question.setCorrectAnswer(rs.getString("correct_answer"));
                questions.add(question);
            }
        } catch (SQLException e) {
            System.err.println("Error getting questions: " + e.getMessage());
        }
        return questions;
    }

    /**
     * Update student's score in the database
     */
    public void updateStudentScore(String studentId, int score) {
        String sql = "UPDATE students SET score = ? WHERE student_id = ?";
        try (Connection connection = DriverManager.getConnection(
                DatabaseConfig.FULL_URL, DatabaseConfig.USER, DatabaseConfig.PASSWORD);
             PreparedStatement pstmt = connection.prepareStatement(sql)) {
            
            pstmt.setInt(1, score);
            pstmt.setString(2, studentId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error updating student score: " + e.getMessage());
        }
    }

    /**
     * Test database connection
     */
    public boolean testConnection() {
        try (Connection connection = DriverManager.getConnection(
                DatabaseConfig.FULL_URL, DatabaseConfig.USER, DatabaseConfig.PASSWORD)) {
            System.out.println("✓ MySQL database connection successful!");
            System.out.println("Database: " + connection.getMetaData().getDatabaseProductName() + 
                             " " + connection.getMetaData().getDatabaseProductVersion());
            return true;
        } catch (SQLException e) {
            System.err.println("✗ MySQL database connection failed: " + e.getMessage());
            return false;
        }
    }
}
