#!/bin/bash

# Quiz App Launcher Script
# This script builds and runs the JavaFX Quiz Application with MySQL Database

echo "Building and launching Quiz App with MySQL Database..."
echo "====================================================="

# Navigate to project directory
cd "$(dirname "$0")"

# Build the project
echo "Building the project..."
mvn clean compile

if [ $? -eq 0 ]; then
    echo "Build successful! Launching the application..."
    echo "Connecting to MySQL database on Clever Cloud..."
    # Run the JavaFX application
    mvn javafx:run
else
    echo "Build failed! Please check for errors above."
    exit 1
fi
