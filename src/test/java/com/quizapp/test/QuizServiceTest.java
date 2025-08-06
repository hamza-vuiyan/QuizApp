package com.quizapp.test;

import com.quizapp.service.QuizService;
import com.quizapp.model.Student;
import com.quizapp.model.Question;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;

/**
 * Unit tests for QuizService
 */
public class QuizServiceTest {
    
    private QuizService quizService;
    
    @BeforeEach
    void setUp() {
        quizService = new QuizService();
    }
    
    @Test
    void testAuthenticateStudent_ValidId() {
        // This test requires the database to be initialized
        String validId = "IT22012";
        Student student = quizService.authenticateStudent(validId);
        assertNotNull(student);
        assertEquals(validId, student.getStudentId());
    }
    
    @Test
    void testAuthenticateStudent_InvalidId() {
        String invalidId = "INVALID";
        Student student = quizService.authenticateStudent(invalidId);
        assertNull(student);
    }
    
    @Test
    void testAuthenticateStudent_EmptyId() {
        Student student = quizService.authenticateStudent("");
        assertNull(student);
    }
    
    @Test
    void testAuthenticateStudent_NullId() {
        Student student = quizService.authenticateStudent(null);
        assertNull(student);
    }
    
    @Test
    void testCalculateScore() {
        // Create sample questions
        Question q1 = new Question("Question 1", "A", "B", "C", "D", "A");
        Question q2 = new Question("Question 2", "A", "B", "C", "D", "B");
        List<Question> questions = Arrays.asList(q1, q2);
        
        // Test all correct answers
        List<String> correctAnswers = Arrays.asList("A", "B");
        int score = quizService.calculateScore(questions, correctAnswers);
        assertEquals(2, score);
        
        // Test partial correct answers
        List<String> partialAnswers = Arrays.asList("A", "C");
        score = quizService.calculateScore(questions, partialAnswers);
        assertEquals(1, score);
        
        // Test no correct answers
        List<String> wrongAnswers = Arrays.asList("B", "A");
        score = quizService.calculateScore(questions, wrongAnswers);
        assertEquals(0, score);
    }
    
    @Test
    void testCalculateScore_MismatchedLists() {
        Question q1 = new Question("Question 1", "A", "B", "C", "D", "A");
        List<Question> questions = Arrays.asList(q1);
        List<String> answers = Arrays.asList("A", "B"); // More answers than questions
        
        int score = quizService.calculateScore(questions, answers);
        assertEquals(0, score); // Should return 0 for mismatched lists
    }
}
