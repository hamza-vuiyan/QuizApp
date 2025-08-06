# Quiz App

A JavaFX-based quiz application with database integration using Maven.

## Features

- **Student Authentication**: Students must enter their pre-stored Student ID to access the quiz
- **Interactive Quiz**: 2 Multiple Choice Questions with 4 options each
- **Score Tracking**: Scores are automatically calculated and saved to the database
- **Modern UI**: Clean, responsive interface built with JavaFX and FXML
- **Database Integration**: SQLite database for storing student data and quiz results

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/quizapp/
│   │       ├── QuizApplication.java      # Main application class
│   │       ├── controller/               # FXML Controllers
│   │       │   ├── WelcomeController.java
│   │       │   ├── QuizController.java
│   │       │   └── ResultController.java
│   │       ├── model/                    # Data models
│   │       │   ├── Student.java
│   │       │   └── Question.java
│   │       ├── service/                  # Business logic
│   │       │   └── QuizService.java
│   │       └── database/                 # Database operations
│   │           └── DatabaseManager.java
│   └── resources/
│       └── com/quizapp/
│           ├── fxml/                     # FXML layouts
│           │   ├── welcome.fxml
│           │   ├── quiz.fxml
│           │   └── result.fxml
│           └── css/                      # Stylesheets
│               └── style.css
```

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

## How to Run

1. **Clone or download the project**
2. **Navigate to the project directory**:
   ```bash
   cd QuizApp
   ```

3. **Build the project**:
   ```bash
   mvn clean compile
   ```

4. **Run the application**:
   ```bash
   mvn javafx:run
   ```

## Sample Data

The application comes pre-loaded with sample data:

### Students:
- **IT22012** - রহিম আহমেদ (Rahim Ahmed)
- **IT22013** - ফাতেমা খাতুন (Fatema Khatun)
- **IT22014** - করিম উদ্দিন (Karim Uddin)
- **IT22015** - সালমা বেগম (Salma Begum)

### Questions (Bengali Grammar):
1. 'বাংলা' শব্দটি কোন ভাষা থেকে এসেছে?
   - A) সংস্কৃত  B) ফার্সি  C) আরবি  D) তুর্কি
   - **Correct Answer: A**

2. বাংলা ভাষায় মোট স্বরবর্ণ কতটি?
   - A) ৯টি  B) ১০টি  C) ১১টি  D) ১২টি
   - **Correct Answer: C**

## How to Use

1. **Welcome Page**: Enter one of the sample Student IDs (IT22012, IT22013, IT22014, or IT22015)
2. **Quiz Page**: Answer the 2 multiple-choice questions by selecting the appropriate radio buttons
3. **Navigation**: Use "Next" to move between questions and "Submit Quiz" to finish
4. **Results Page**: View your score and percentage, then choose to take the quiz again or exit

## Database

- The application uses MySQL database (hosted on Clever Cloud)
- Database connection is automatically established on application startup
- Student data and scores are stored persistently in the cloud database
- No local database files are created

## Technologies Used

- **JavaFX 17**: UI framework
- **FXML**: UI layout definition
- **CSS**: Styling
- **MySQL**: Cloud-hosted database
- **Maven**: Build tool and dependency management

## Building Executable JAR

To create an executable JAR file:

```bash
mvn clean package
```

The JAR file will be created in the `target/` directory.

## Customization

- **Add more questions**: Modify the `insertInitialData()` method in `DatabaseManager.java`
- **Add more students**: Add entries in the `insertInitialData()` method
- **Modify styling**: Edit `/src/main/resources/com/quizapp/css/style.css`
- **Change UI layout**: Modify the FXML files in `/src/main/resources/com/quizapp/fxml/`
