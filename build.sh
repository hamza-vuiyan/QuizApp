#!/bin/bash

# Quiz App Build Script
# This script builds the JavaFX Quiz Application

echo "Building Quiz App..."
echo "===================="

# Navigate to project directory
cd "$(dirname "$0")"

# Clean and compile the project
echo "Cleaning and compiling..."
mvn clean compile

if [ $? -eq 0 ]; then
    echo "✓ Build successful!"
    
    # Run tests
    echo "Running tests..."
    mvn test
    
    if [ $? -eq 0 ]; then
        echo "✓ All tests passed!"
    else
        echo "⚠ Some tests failed, but build is still usable."
    fi
    
    # Package the application
    echo "Packaging application..."
    mvn package
    
    if [ $? -eq 0 ]; then
        echo "✓ Application packaged successfully!"
        echo ""
        echo "You can now:"
        echo "1. Run the app with: ./run.sh"
        echo "2. Or use: mvn javafx:run"
        echo "3. Or run the JAR: java -jar target/quiz-app-1.0.0.jar"
    fi
else
    echo "✗ Build failed! Please check for errors above."
    exit 1
fi
