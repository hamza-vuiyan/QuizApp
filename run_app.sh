#!/bin/bash

echo "🚀 Starting Quiz App..."
echo "========================"

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo "❌ Java is not installed or not in PATH"
    exit 1
fi

# Check if Maven is installed
if ! command -v mvn &> /dev/null; then
    echo "❌ Maven is not installed or not in PATH"
    exit 1
fi

echo "✓ Java and Maven are available"

# Compile and run the application
echo "📦 Compiling project..."
mvn clean compile

if [ $? -eq 0 ]; then
    echo "✓ Compilation successful"
    echo "🎮 Starting Quiz App GUI..."
    echo "💡 Use one of these Student IDs to log in:"
    echo "   - IT22012 (রহিম আহমেদ - Rahim Ahmed)"
    echo "   - IT22013 (ফাতেমা খাতুন - Fatema Khatun)" 
    echo "   - IT22014 (করিম উদ্দিন - Karim Uddin)"
    echo "   - IT22015 (সালমা বেগম - Salma Begum)"
    echo "========================"
    mvn javafx:run
else
    echo "❌ Compilation failed"
    exit 1
fi
