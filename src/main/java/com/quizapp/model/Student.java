package com.quizapp.model;

/**
 * Student model class representing a student in the database
 */
public class Student {
    private String studentId;
    private String name;
    private int score;

    public Student() {}

    public Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
        this.score = 0;
    }

    public Student(String studentId, String name, int score) {
        this.studentId = studentId;
        this.name = name;
        this.score = score;
    }

    // Getters and Setters
    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    @Override
    public String toString() {
        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", name='" + name + '\'' +
                ", score=" + score +
                '}';
    }
}
