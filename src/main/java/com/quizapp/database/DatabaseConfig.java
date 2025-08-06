package com.quizapp.database;

/**
 * Database configuration constants
 */
public class DatabaseConfig {
    // MySQL Database Configuration
    public static final String URL = "jdbc:mysql://b3p5m8nhncgiqy1daeus-mysql.services.clever-cloud.com:3306/b3p5m8nhncgiqy1daeus";
    public static final String USER = "urowmyrks8sa1rih";
    public static final String PASSWORD = "RsKRqsn19uGmkebas6WR";
    
    // Connection parameters for better performance and reliability
    public static final String FULL_URL = URL + 
        "?useSSL=true" +
        "&serverTimezone=UTC" +
        "&allowPublicKeyRetrieval=true" +
        "&useUnicode=true" +
        "&characterEncoding=utf8";
    
    private DatabaseConfig() {
        // Utility class - no instantiation
    }
}
