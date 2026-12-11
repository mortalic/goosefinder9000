#!/bin/bash

# Goose Finder 9000 Build Script
# This script builds the Android application and runs tests

echo "Building Goose Finder 9000 Android application..."

# Check if gradlew exists
if [ ! -f "./gradlew" ]; then
    echo "Error: gradlew not found in current directory"
    exit 1
fi

# Make gradlew executable
chmod +x ./gradlew

# Clean previous builds
echo "Cleaning previous builds..."
./gradlew clean

# Build debug version
echo "Building debug version..."
./gradlew assembleDebug

# Run tests
echo "Running tests..."
./gradlew test

# Run instrumentation tests
echo "Running instrumentation tests..."
./gradlew connectedAndroidTest

echo "Build completed successfully!"
echo "Debug APK available at: app/build/outputs/apk/debug/app-debug.apk"
