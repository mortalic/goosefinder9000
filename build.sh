
This script will:
1. Clean previous builds
2. Build the debug version
3. Run all tests
4. Run instrumentation tests

## Installing on a Physical Device

### Prerequisites
- Android device with USB debugging enabled
- USB cable
- ADB (Android Debug Bridge) installed on your computer

### Installation Steps

1. **Enable Developer Options and USB Debugging**:
   - Go to Settings → About Phone
   - Tap "Build Number" 7 times to enable Developer Options
   - Go back to Settings → Developer Options
   - Enable "USB Debugging"

2. **Connect Your Device**:
   - Connect your Android device to your computer via USB cable

3. **Install the App**:
   ```bash
   ./gradlew installDebug
   ```

   Or using ADB directly:
   ```bash
   adb install app/build/outputs/apk/debug/app-debug.apk
   ```

4. **Run the App**:
   - Find "Goose Finder 9000" in your app drawer
   - Tap to launch the application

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
