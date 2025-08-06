# Quiz App Configuration Guide

This file explains how to customize the Quiz App by adding more students and questions.

## Database Configuration

The application now uses a MySQL database hosted on Clever Cloud. The connection details are configured in `src/main/java/com/quizapp/database/DatabaseConfig.java`.

## Adding More Students

To add more students, modify the `insertInitialData()` method in `src/main/java/com/quizapp/database/DatabaseManager.java`:

```java
// Add new students like this:
insertStudent(connection, new Student("IT22013", "Michael Wilson"));
insertStudent(connection, new Student("IT22014", "Sarah Davis"));
```

## Adding More Questions

To add more questions, modify the same method:

```java
// Add new questions like this:
insertQuestion(connection, new Question(
    "What is the largest planet in our solar system?",
    "Earth", "Jupiter", "Saturn", "Mars", "B"
));

insertQuestion(connection, new Question(
    "Which year did World War II end?",
    "1943", "1944", "1945", "1946", "C"
));
```

## Question Format

Each question must have:
- Question text
- Four options (A, B, C, D)
- Correct answer (A, B, C, or D)

## Database Reset

The application uses a cloud-hosted MySQL database. To reset the data:
1. The tables will be automatically created if they don't exist
2. Initial data is only inserted if the tables are empty
3. To completely reset, you would need to manually drop the tables from the MySQL database

## Database Connection

The application connects to:
- **Host**: Clever Cloud MySQL server
- **Database**: b3p5m8nhncgiqy1daeus
- **Connection**: Automatic on application startup

## Customizing UI

- **Colors and Styles**: Edit `src/main/resources/com/quizapp/css/style.css`
- **Layout**: Edit the FXML files in `src/main/resources/com/quizapp/fxml/`
- **Application Title**: Change in `QuizApplication.java`

## Building and Running

- **Development**: `mvn javafx:run`
- **Build**: `./build.sh` or `mvn clean package`
- **Run**: `./run.sh`

## Sample Student IDs (Current)

- IT22012 - John Doe

## Sample Questions (Current)

1. What is the capital of France? (Answer: C - Paris)
2. Which programming language is known for 'Write Once, Run Anywhere'? (Answer: B - Java)
