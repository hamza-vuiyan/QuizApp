package com.quizapp;

import java.sql.Connection;
import java.sql.DriverManager;

public class SimpleTest {
    public static void main(String[] args) {
        System.out.println("Testing basic MySQL connection...");
        
        String url = "jdbc:mysql://b3p5m8nhncgiqy1daeus-mysql.services.clever-cloud.com:3306/b3p5m8nhncgiqy1daeus?useSSL=true&serverTimezone=UTC&allowPublicKeyRetrieval=true";
        String user = "urowmyrks8sa1rih";
        String password = "RsKRqsn19uGmkebas6WR";
        
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            System.out.println("✅ Database connection successful!");
            System.out.println("Database: " + conn.getMetaData().getDatabaseProductName());
        } catch (Exception e) {
            System.out.println("❌ Database connection failed: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
