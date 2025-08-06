package com.quizapp.test;

import com.quizapp.database.DatabaseConfig;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Simple test to verify MySQL database connection
 */
public class DatabaseConnectionTest {
    
    public static void main(String[] args) {
        System.out.println("Testing MySQL database connection...");
        System.out.println("=====================================");
        
        try (Connection connection = DriverManager.getConnection(
                DatabaseConfig.FULL_URL, 
                DatabaseConfig.USER, 
                DatabaseConfig.PASSWORD)) {
            
            System.out.println("✓ Successfully connected to MySQL database!");
            System.out.println("Database URL: " + DatabaseConfig.URL);
            System.out.println("Connection valid: " + connection.isValid(5));
            System.out.println("Database product: " + connection.getMetaData().getDatabaseProductName());
            System.out.println("Database version: " + connection.getMetaData().getDatabaseProductVersion());
            
        } catch (SQLException e) {
            System.err.println("✗ Failed to connect to MySQL database:");
            System.err.println("Error: " + e.getMessage());
            System.err.println("SQL State: " + e.getSQLState());
            System.err.println("Error Code: " + e.getErrorCode());
        }
    }
}
