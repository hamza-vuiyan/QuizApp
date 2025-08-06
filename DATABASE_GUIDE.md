# Database Query Guide - How to Check Scores via Terminal

This guide shows you how to connect to the MySQL database and check student scores using the terminal.

## Database Connection Details

- **Host**: `b3p5m8nhncgiqy1daeus-mysql.services.clever-cloud.com`
- **Port**: `3306`
- **Database**: `b3p5m8nhncgiqy1daeus`
- **Username**: `urowmyrks8sa1rih`
- **Password**: `RsKRqsn19uGmkebas6WR`

## Method 1: Using MySQL Command Line Client

### Install MySQL Client (if not already installed)
```bash
# Ubuntu/Debian
sudo apt update
sudo apt install mysql-client

# CentOS/RHEL
sudo yum install mysql

# macOS (with Homebrew)
brew install mysql-client
```

### Connect to Database
```bash
mysql -h b3p5m8nhncgiqy1daeus-mysql.services.clever-cloud.com -P 3306 -u urowmyrks8sa1rih -p b3p5m8nhncgiqy1daeus
```
**Note**: When prompted, enter password: `RsKRqsn19uGmkebas6WR`

### Useful Queries Once Connected

#### 1. View All Students and Their Scores
```sql
SELECT * FROM students;
```

#### 2. View Students Ordered by Score (Highest First)
```sql
SELECT student_id, name, score FROM students ORDER BY score DESC;
```

#### 3. Check Specific Student's Score
```sql
SELECT student_id, name, score FROM students WHERE student_id = 'IT22012';
```

#### 4. View All Students with Non-Zero Scores
```sql
SELECT student_id, name, score FROM students WHERE score > 0;
```

#### 5. Calculate Average Score
```sql
SELECT AVG(score) as average_score FROM students WHERE score > 0;
```

#### 6. Count Students Who Took the Quiz
```sql
SELECT COUNT(*) as students_who_took_quiz FROM students WHERE score > 0;
```

#### 7. View Questions (for reference)
```sql
SELECT * FROM questions;
```

#### 8. Show Table Structure
```sql
DESCRIBE students;
DESCRIBE questions;
```

## Method 2: One-Line Terminal Commands

### View All Students (without entering MySQL prompt)
```bash
mysql -h b3p5m8nhncgiqy1daeus-mysql.services.clever-cloud.com -P 3306 -u urowmyrks8sa1rih -p'RsKRqsn19uGmkebas6WR' b3p5m8nhncgiqy1daeus -e "SELECT * FROM students;"
```

### Check Specific Student Score
```bash
mysql -h b3p5m8nhncgiqy1daeus-mysql.services.clever-cloud.com -P 3306 -u urowmyrks8sa1rih -p'RsKRqsn19uGmkebas6WR' b3p5m8nhncgiqy1daeus -e "SELECT student_id, name, score FROM students WHERE student_id = 'IT22012';"
```

### View Students with Scores (Non-Zero)
```bash
mysql -h b3p5m8nhncgiqy1daeus-mysql.services.clever-cloud.com -P 3306 -u urowmyrks8sa1rih -p'RsKRqsn19uGmkebas6WR' b3p5m8nhncgiqy1daeus -e "SELECT student_id, name, score FROM students WHERE score > 0 ORDER BY score DESC;"
```

## Method 3: Using Java Application (Built-in)

Create a simple Java class to query the database:

### Create DatabaseQuery.java
```java
import com.quizapp.database.DatabaseManager;
import com.quizapp.model.Student;

public class DatabaseQuery {
    public static void main(String[] args) {
        DatabaseManager db = DatabaseManager.getInstance();
        
        if (!db.testConnection()) {
            System.out.println("Failed to connect to database");
            return;
        }
        
        System.out.println("=== CURRENT STUDENT SCORES ===");
        String[] ids = {"IT22012", "IT22013", "IT22014", "IT22015"};
        
        for (String id : ids) {
            Student student = db.getStudentById(id);
            if (student != null) {
                System.out.printf("%-8s | %-20s | Score: %d/92 (%.1f%%)\n", 
                    student.getStudentId(), 
                    student.getName(), 
                    student.getScore(),
                    (student.getScore() / 92.0) * 100);
            }
        }
    }
}
```

### Compile and Run
```bash
cd /home/amir/Downloads/QuizApp
javac -cp "target/classes:$(mvn dependency:build-classpath | grep -v INFO)" DatabaseQuery.java
java -cp ".:target/classes:$(mvn dependency:build-classpath | grep -v INFO)" DatabaseQuery
```

## Current Student Information

### Active Student IDs:
- **IT22012** - রহিম আহমেদ (Rahim Ahmed)
- **IT22013** - ফাতেমা খাতুন (Fatema Khatun)  
- **IT22014** - করিম উদ্দিন (Karim Uddin)
- **IT22015** - সালমা বেগম (Salma Begum)

### Scoring System:
- **Each correct answer**: 46 points
- **Maximum possible score**: 92 points (2 questions × 46 points)
- **Score meanings**:
  - 0 points = No quiz taken or all wrong
  - 46 points = 1 correct answer (50%)
  - 92 points = 2 correct answers (100%)

## Quick Reference Commands

```bash
# Connect to database interactively
mysql -h b3p5m8nhncgiqy1daeus-mysql.services.clever-cloud.com -P 3306 -u urowmyrks8sa1rih -p b3p5m8nhncgiqy1daeus

# Check all scores quickly
mysql -h b3p5m8nhncgiqy1daeus-mysql.services.clever-cloud.com -P 3306 -u urowmyrks8sa1rih -p'RsKRqsn19uGmkebas6WR' b3p5m8nhncgiqy1daeus -e "SELECT student_id, name, score FROM students ORDER BY score DESC;"

# Check if anyone took the quiz
mysql -h b3p5m8nhncgiqy1daeus-mysql.services.clever-cloud.com -P 3306 -u urowmyrks8sa1rih -p'RsKRqsn19uGmkebas6WR' b3p5m8nhncgiqy1daeus -e "SELECT COUNT(*) as quiz_takers FROM students WHERE score > 0;"
```

## Troubleshooting

### If MySQL client is not found:
```bash
sudo apt update
sudo apt install mysql-client-core-8.0
```

### If connection fails:
1. Check internet connection
2. Verify the database credentials are correct
3. Make sure you're using the exact host and port
4. Try adding `--ssl-mode=REQUIRED` to the mysql command

### If you get "Access denied":
Double-check the username and password. The password should be: `RsKRqsn19uGmkebas6WR`
