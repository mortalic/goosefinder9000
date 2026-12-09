# Project Conventions

## Project
This is an empty Android application project initialized with basic structure and dependencies. The entry point is MainActivity.java which is launched when the app starts.

## Layout
- `app/` - Main Android application module with src code, resources, and build configuration
- `gradle/` - Gradle wrapper files for build automation
- `build.gradle` - Top-level project build configuration
- `settings.gradle` - Gradle settings file

## Language and tooling
- Language: Java 8
- Package manager: Gradle
- Build command: `./gradlew build`
- Test runner: AndroidJUnitRunner
- Lint: Built-in Android lint tools

## Code style
- Package naming follows standard Android convention: com.example.emptyapp
- Activity class names follow Android conventions
- Resource files use standard Android naming conventions
- No specific error handling or logging patterns defined yet

## Testing
Tests would be placed in `app/src/test/` and `app/src/androidTest/` directories following Android testing conventions.
New features must include appropriate unit tests and instrumentation tests.

## Do not
- Modify generated files or build artifacts
- Change core Gradle configuration unless necessary
- Alter the basic project structure
