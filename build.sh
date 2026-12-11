
This script will:
1. Clean previous builds
2. Build the debug version
3. Run all tests
4. Run instrumentation tests

## Project Structure

- `app/src/main/java/com/example/emptyapp/` - Main source code
- `app/src/main/res/` - Resources (layouts, drawables, etc.)
- `app/build.gradle` - Build configuration
- `.github/workflows/android-tests.yml` - GitHub Actions workflow for CI/CD
- `build.sh` - Build automation script

## Dependencies

The app uses:
- CameraX for camera functionality
- TensorFlow Lite for machine learning model integration
- AndroidX libraries for compatibility
- Espresso for UI testing
- JUnit for unit testing

## Running on Device

1. Connect an Android device via USB
2. Enable Developer Options and USB Debugging
3. Run the app using Android Studio or command line:
   ```bash
   ./gradlew installDebug
   ```

## Testing

The project includes both unit tests and instrumentation tests:

- Unit tests: `app/src/test/`
- Instrumentation tests: `app/src/androidTest/`

Tests can be run with:
