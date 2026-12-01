# Avatar Tellekynezix – Multimodal Input and Avatar Motion Synchronization

## Project Information

- Author: Tonika Devi Avanigadda
- Course: SE 640 – Foundations of Software Engineering
- University: St. Cloud State University
- Instructor: Dr. Adriano Cavalcanti
- Semester: Fall 2026
- Assignment: Midterm Exam
- Engineering Ticket: UI-03
- GitHub Ticket: #55
- Platform: Android
- Programming Language: Kotlin

## 1. Project Overview

This project extends the existing Avatar Tellekynezix Android application by implementing multimodal input processing and real-time motion synchronization between an Android device and a simulated 3D Avatar.

The application supports touchscreen controls, accelerometer input, gyroscope input, normalized motion commands, timestamp generation, command sequence tracking, and command rate limiting.

The Midterm implementation builds upon the interactive 3D Avatar visualization developed during Lab 3 (UI-01) and the real-time telemetry dashboard developed during Project 1 (UI-02).

The application integrates these capabilities into a unified Android Avatar control system.

## 2. Project Objectives

- Implement touchscreen-based Avatar motion controls.
- Integrate Android accelerometer and gyroscope sensors.
- Normalize motion input values into a controlled range.
- Generate timestamped motion commands.
- Assign sequential identifiers to accepted commands.
- Control command transmission frequency.
- Synchronize motion commands with the simulated 3D Avatar.
- Support simultaneous sensor and secondary actuator control.
- Preserve existing telemetry functionality.
- Validate implementation through automated and manual testing.

## 3. Implemented Features

### 3.1 Multimodal Input

- Manual touchscreen control mode.
- Sensor and actuator control mode.
- Accelerometer availability detection.
- Gyroscope availability detection.
- Motion sensor enable and disable functionality.
- Pitch, yaw, and roll controls.
- Secondary simulated actuator control.

### 3.2 Motion Command Processing

- Input normalization between -1.0 and +1.0.
- Invalid input handling.
- Timestamped motion commands.
- Sequential command identification.
- Input source identification.
- Command rate limiting.
- Accepted and dropped command counters.
- Motion synchronization status monitoring.

### 3.3 Avatar Motion Synchronization

- Real-time 3D Avatar orientation updates.
- Pitch rotation.
- Yaw rotation.
- Roll rotation.
- Vertical movement through a simulated secondary actuator.
- Motion source visualization.
- Command sequence visualization.
- Reset View functionality.
- Reset Motion functionality.

### 3.4 Existing Telemetry Functionality

- Real-time telemetry dashboard.
- Mock Mode and Live Mode.
- Asynchronous telemetry updates.
- Connection status monitoring.
- Latency and throughput monitoring.
- Packet loss monitoring.
- RSSI and SNR monitoring.
- Avatar system status.
- Color-coded system warnings.
- Offline and error handling.
- Automatic backend recovery.

## 4. Development Environment

| Component | Technology |
|---|---|
| Operating System | Windows 11 |
| Development Environment | Android Studio |
| Programming Language | Kotlin |
| User Interface | Jetpack Compose |
| Design Framework | Material 3 |
| 3D Rendering | SceneView 2.3.3 |
| Rendering Engine | Filament |
| 3D Model | CesiumMan.glb |
| Android SDK | 37 |
| Minimum SDK | 24 |
| Testing Device | Pixel 6 API 35 Emulator |
| Emulator Operating System | Android 15 |
| Gradle | 9.6.0 |
| Backend Language | Python 3.11.9 |
| Unit Testing | JUnit |
| UI Testing | Jetpack Compose UI Testing |

## 5. Project Structure

    AvatarTellekynezix/
    ├── app/
    │   ├── src/
    │   │   ├── main/
    │   │   │   ├── assets/
    │   │   │   │   └── models/
    │   │   │   │       └── CesiumMan.glb
    │   │   │   ├── java/
    │   │   │   │   └── com.tonikadevi.avatartellekynezix/
    │   │   │   │       ├── MainActivity.kt
    │   │   │   │       ├── Avatar3DViewer.kt
    │   │   │   │       ├── motion/
    │   │   │   │       │   ├── MotionCommand.kt
    │   │   │   │       │   ├── MotionController.kt
    │   │   │   │       │   ├── MotionSensorManager.kt
    │   │   │   │       │   ├── MotionViewModel.kt
    │   │   │   │       │   └── MotionControlPanel.kt
    │   │   │   │       ├── telemetry/
    │   │   │   │       │   ├── TelemetryData.kt
    │   │   │   │       │   ├── TelemetrySource.kt
    │   │   │   │       │   ├── MockTelemetrySource.kt
    │   │   │   │       │   ├── LiveTelemetrySource.kt
    │   │   │   │       │   ├── TelemetryViewModel.kt
    │   │   │   │       │   ├── TelemetryDashboard.kt
    │   │   │   │       │   └── TelemetryModeSelector.kt
    │   │   │   │       └── ui.theme/
    │   │   │   └── AndroidManifest.xml
    │   │   ├── debug/
    │   │   │   └── AndroidManifest.xml
    │   │   ├── test/
    │   │   │   ├── MotionControllerTest.kt
    │   │   │   ├── MockTelemetrySourceTest.kt
    │   │   │   └── ExampleUnitTest.kt
    │   │   └── androidTest/
    │   │       ├── MotionControlPanelTest.kt
    │   │       ├── TelemetryDashboardTest.kt
    │   │       └── ExampleInstrumentedTest.kt
    │   └── build.gradle.kts
    ├── backend/
    │   └── telemetry_server.py
    ├── gradle/
    ├── build.gradle.kts
    ├── gradle.properties
    ├── gradlew
    ├── gradlew.bat
    ├── settings.gradle.kts
    └── README.md

The test package hierarchy is abbreviated in this structure for readability.

## 6. System Architecture

The application uses a modular architecture that separates input collection, motion processing, application state management, 3D rendering, and telemetry communication.

### 6.1 Motion Processing Architecture

    Touchscreen Input
            |
            v
    MotionControlPanel
            |
            v
    MotionViewModel <--- MotionSensorManager
            |                    ^
            |                    |
            |           Accelerometer / Gyroscope
            v
    MotionController
            |
            v
    Normalized MotionCommand
            |
            v
    MotionViewModel State
            |
            v
    Avatar3DViewer
            |
            v
    Simulated 3D Avatar

### 6.2 Telemetry Architecture

    MockTelemetrySource      Python HTTP Backend
             |                       |
             |               LiveTelemetrySource
             |                       |
             +-----------+-----------+
                         |
                         v
                TelemetryViewModel
                         |
                         v
                TelemetryDashboard

Motion processing and telemetry monitoring operate as separate application components.

## 7. Motion Module Components

### MotionCommand.kt

Defines the motion command data structure and input source information. Each command contains normalized pitch, yaw, roll, secondary actuator value, timestamp, and sequence number.

### MotionController.kt

Processes motion input, validates numerical values, performs normalization, applies command rate limiting, generates timestamps, and maintains accepted and dropped command counters.

### MotionSensorManager.kt

Manages Android sensor access and receives accelerometer and gyroscope events through the Android SensorManager framework.

### MotionViewModel.kt

Maintains motion-related application state, processes touchscreen and sensor inputs, publishes accepted motion commands, and manages motion reset operations.

### MotionControlPanel.kt

Provides the Jetpack Compose interface for sensor configuration, touchscreen controls, secondary actuator control, motion command monitoring, and reset functionality.

### Avatar3DViewer.kt

Displays the CesiumMan 3D model and applies accepted motion commands to its orientation and position using SceneView.

### MainActivity.kt

Integrates the 3D Avatar viewer, motion control panel, Avatar information, and existing telemetry dashboard into the Android application.

## 8. Motion Normalization

Motion values are normalized to the range -1.0 to +1.0.

The normalization operation divides the input value by its configured maximum and constrains the result to the supported range.

Invalid numerical values and invalid normalization limits return a neutral value of zero.

Normalization prevents unsupported motion values from being applied to the simulated Avatar.

## 9. Motion Command Rate Limiting

The MotionController uses a default minimum command interval of 100 milliseconds.

- Minimum interval: 100 milliseconds.
- Nominal maximum regular command frequency: 10 commands per second.
- Commands arriving before the minimum interval are rejected.
- Rejected commands increment the dropped command counter.
- Accepted commands receive a timestamp and sequence number.
- Forced reset commands bypass the regular rate limiter.

A monotonic clock is used for interval measurement, while the system clock supplies command timestamps.

This approach controls excessive command generation from high-frequency sensor events.

## 10. Avatar Motion Mapping

| Motion Parameter | Normalized Range | Avatar Transformation |
|---|---|---|
| Pitch | -1.0 to +1.0 | X-axis rotation up to ±45 degrees |
| Yaw | -1.0 to +1.0 | Y-axis rotation up to ±90 degrees |
| Roll | -1.0 to +1.0 | Z-axis rotation up to ±45 degrees |
| Secondary actuator | -1.0 to +1.0 | Vertical displacement up to ±0.15 scene units |

The secondary actuator represents simulated movement rather than a physical robotic actuator.

## 11. Installation and Setup

1. Install Android Studio and Python 3.
2. Open the AvatarTellekynezix project in Android Studio.
3. Allow Gradle synchronization to complete.
4. Install the required Android SDK components.
5. Create or launch a Pixel 6 API 35 emulator.
6. Select the app run configuration.
7. Run the Android application.

To build the debug application from the project root:

    .\gradlew.bat assembleDebug

The debug APK is generated under:

    app/build/outputs/apk/debug/

## 12. Running Touchscreen Motion Controls

1. Launch the Android application.
2. Navigate to Avatar Motion Controls.
3. Disable Enable Motion Sensors.
4. Adjust the Pitch slider.
5. Adjust the Yaw slider.
6. Adjust the Roll slider.
7. Adjust the Secondary Actuator slider.
8. Observe the motion command monitor.
9. Return to the 3D Avatar viewer.
10. Verify the corresponding orientation and position changes.
11. Select Reset Motion to restore the neutral motion state.

## 13. Running Virtual Sensor Controls

1. Launch the Android application on the Pixel 6 emulator.
2. Navigate to Avatar Motion Controls.
3. Verify accelerometer and gyroscope availability.
4. Enable Motion Sensors.
5. Open the emulator Extended Controls using the three-dot menu.
6. Select Virtual sensors.
7. Select Device Pose.
8. Adjust the X-Rot, Y-Rot, and Z-Rot controls.
9. Observe the resulting Avatar orientation changes.
10. Inspect the input source, command sequence, and timestamp.
11. Adjust the secondary actuator while sensor mode is enabled.
12. Disable motion sensors when testing is complete.

Disabling Android automatic screen rotation can help prevent application layout changes during virtual sensor testing.

## 14. Running Mock Telemetry Mode

1. Launch the Android application.
2. Scroll to the telemetry dashboard.
3. Select Mock Mode.
4. Observe changing telemetry measurements.
5. Verify connection status and system warnings.

Mock Mode does not require an external backend.

## 15. Running Live Telemetry Mode

Open a PowerShell terminal from the project root:

    cd backend
    python telemetry_server.py

The backend endpoint is:

    http://127.0.0.1:8000/telemetry

Keep the backend terminal running.

Open a second PowerShell terminal and verify the emulator connection:

    & "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe" devices

Configure reverse port forwarding:

    & "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe" reverse tcp:8000 tcp:8000

Verify the configuration:

    & "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe" reverse --list

Return to the Android application and select Live Mode.

The telemetry dashboard should display CONNECTED and changing telemetry measurements.

Repeat the ADB reverse configuration if the emulator is restarted or the connection is lost.

## 16. Automated Testing

### 16.1 Midterm Motion Controller Unit Tests

Test file:

    MotionControllerTest.kt

Execution command:

    .\gradlew.bat testDebugUnitTest --tests "*MotionControllerTest"

Results:

- Total tests: 12
- Passed: 12
- Failed: 0
- Skipped: 0
- Success rate: 100%

### 16.2 Midterm Motion Control UI Tests

Test file:

    MotionControlPanelTest.kt

Execution command:

    .\gradlew.bat connectedDebugAndroidTest "-Pandroid.testInstrumentationRunnerArguments.class=com.tonikadevi.avatartellekynezix.motion.MotionControlPanelTest"

Results:

- Total tests: 7
- Passed: 7
- Failed: 0
- Skipped: 0
- Success rate: 100%

### 16.3 Complete Unit Test Suite

Execution command:

    .\gradlew.bat testDebugUnitTest

Results:

| Test Class | Passed | Failed |
|---|---:|---:|
| MotionControllerTest | 12 | 0 |
| MockTelemetrySourceTest | 7 | 0 |
| ExampleUnitTest | 1 | 0 |
| Total | 20 | 0 |

Unit test report:

    app/build/reports/tests/testDebugUnitTest/index.html

### 16.4 Complete Android Instrumented Test Suite

Execution command:

    .\gradlew.bat connectedDebugAndroidTest

Results:

| Test Class | Passed | Failed |
|---|---:|---:|
| MotionControlPanelTest | 7 | 0 |
| TelemetryDashboardTest | 6 | 0 |
| ExampleInstrumentedTest | 1 | 0 |
| Total | 14 | 0 |

Instrumented test report:

    app/build/reports/androidTests/connected/debug/index.html

### 16.5 Overall Automated Test Results

Testing date: November 30, 2026.

| Category | Tests | Passed | Failed | Skipped |
|---|---:|---:|---:|---:|
| Midterm motion unit tests | 12 | 12 | 0 | 0 |
| Midterm motion UI tests | 7 | 7 | 0 | 0 |
| Existing telemetry unit tests | 7 | 7 | 0 | 0 |
| Existing telemetry UI tests | 6 | 6 | 0 | 0 |
| Example unit test | 1 | 1 | 0 | 0 |
| Example instrumented test | 1 | 1 | 0 | 0 |
| Total | 34 | 34 | 0 | 0 |

- New Midterm automated tests: 19.
- Existing automated tests: 15.
- Overall automated tests: 34.
- Overall success rate: 100%.

## 17. Manual Validation

Manual validation was conducted using the Pixel 6 API 35 emulator.

| Validation Scenario | Result |
|---|---|
| Application build and launch | Passed |
| 3D Avatar rendering | Passed |
| Touchscreen motion controls | Passed |
| Accelerometer availability | Passed |
| Gyroscope availability | Passed |
| Virtual device orientation changes | Passed |
| Avatar motion synchronization | Passed |
| Motion command monitoring | Passed |
| Mock telemetry functionality | Passed |
| Live backend connectivity | Passed |
| Backend disconnection handling | Passed |
| Automatic backend recovery | Passed |

## 18. Telemetry Regression Testing

Regression testing was performed to verify that the Midterm implementation preserved the existing Project 1 telemetry functionality.

### 18.1 Mock Mode Observations

| Measurement | Observation 1 | Observation 2 |
|---|---:|---:|
| Latency | 71.3 ms | 69.3 ms |
| Throughput | 856.0 kbps | 432.2 kbps |
| Packet loss | 4.1% | 2.0% |
| RSSI | -56 dBm | -49 dBm |
| SNR | 10.3 dB | 19.8 dB |
| Avatar status | WARNING | ACTIVE |

The dashboard displayed changing measurements and correctly transitioned between warning and active states.

### 18.2 Live Mode Observations

The Python backend returned valid JSON telemetry through HTTP. The Android application successfully connected using ADB reverse port forwarding.

Observed Android application measurements:

- Connection status: CONNECTED.
- Latency: 31.5 ms.
- Throughput: 528.4 kbps.
- Packet loss: 1.5%.
- RSSI: -71 dBm.
- SNR: 10.6 dB.
- Avatar status: ACTIVE.
- System warnings: No warnings.

### 18.3 Backend Failure and Recovery

The Python backend was stopped while the Android application remained in Live Mode.

The application displayed an ERROR connection status, unavailable measurements, and a backend retry warning.

After restarting the backend, the application restored connectivity.

| Parameter | Server Stopped | Server Restarted |
|---|---|---|
| Connection status | ERROR | CONNECTED |
| Latency | N/A | 106.2 ms |
| Throughput | N/A | 829.9 kbps |
| Packet loss | N/A | 0.6% |
| RSSI | N/A | -66 dBm |
| SNR | N/A | 11.5 dB |
| Avatar status | ERROR | ACTIVE |
| System warnings | Backend unavailable | No warnings |

These observations demonstrate that the existing telemetry functionality remained operational after the Midterm integration.

## 19. Troubleshooting

### Backend Connection Error

- Verify that telemetry_server.py is running.
- Confirm that the backend endpoint is accessible.
- Verify the ADB reverse port mapping.
- Confirm that Live Mode is selected.

### Emulator Orientation Changes

During virtual sensor testing, large device rotations may cause the emulator display to switch between portrait and landscape orientations.

Disable Android automatic screen rotation and return the emulator to portrait orientation when necessary.

### Gradle Dependency Warning

A sun.misc.Unsafe deprecation warning associated with the Protobuf dependency appeared during instrumented testing.

The warning did not prevent successful build completion or test execution.

## 20. Security and Implementation Limitations

- Motion synchronization is demonstrated using a simulated 3D Avatar.
- Sensor testing was conducted using Android emulator virtual sensors.
- Physical Android device testing was not performed.
- Physical robotic hardware was not connected.
- The secondary actuator represents simulated vertical movement.
- Gyroscope-based orientation estimation may accumulate drift over time.
- Accelerometer measurements may be affected by gravity and device movement.
- Motion commands are applied locally to the simulated Avatar.
- The Python backend generates simulated telemetry measurements.
- Live Mode demonstrates actual HTTP communication with a local test backend.
- Cleartext HTTP is enabled for local debug testing.
- Production deployment would require HTTPS, authentication, and additional hardware communication safeguards.
- The automated test results demonstrate successful execution of the implemented test cases but do not establish complete software correctness.

## 21. Future Enhancements

- Physical Android device validation.
- Physical Avatar hardware integration.
- Advanced sensor fusion.
- Gyroscope drift compensation.
- Sensor calibration.
- Individual Avatar joint and head movement.
- Configurable command frequency.
- Remote motion command transmission.
- Motion acknowledgement from physical hardware.
- End-to-end synchronization latency measurement.
- Secure backend communication.
- Historical motion and telemetry storage.
- Improved landscape orientation support.

## 22. Conclusion

The Midterm implementation extends the Avatar Tellekynezix Android application with multimodal input processing and simulated Avatar motion synchronization.

Touchscreen controls, accelerometer and gyroscope inputs, normalized motion commands, timestamps, command sequence tracking, and rate limiting were integrated into the existing application.

The implementation was validated through manual emulator testing and 34 automated tests, all of which passed successfully.

Regression testing confirmed that the existing mock telemetry, live backend communication, error handling, and backend recovery functionality remained operational.

The resulting application provides a foundation for future physical Avatar integration and remote motion control development.

## 23. References

Android Developers. (n.d.). Sensors overview. https://developer.android.com/develop/sensors-and-location/sensors/sensors_overview

Android Developers. (n.d.). Motion sensors. https://developer.android.com/develop/sensors-and-location/sensors/sensors_motion

Android Developers. (n.d.). Understand gestures. https://developer.android.com/develop/ui/compose/touch-input/pointer-input/understand-gestures

Android Developers. (n.d.). Jetpack Compose. https://developer.android.com/compose

Android Developers. (n.d.). Android Debug Bridge (adb). https://developer.android.com/tools/adb

Android Developers. (n.d.). Test your Compose layout. https://developer.android.com/develop/ui/compose/testing

JetBrains. (n.d.). Coroutines guide. https://kotlinlang.org/docs/coroutines-guide.html

Python Software Foundation. (n.d.). http.server — HTTP servers. https://docs.python.org/3/library/http.server.html

SceneView. (n.d.). SceneView Android. GitHub. https://github.com/SceneView/sceneview-android

3C-SCSU. (n.d.). Avatar open-source project. GitHub. https://github.com/3C-SCSU/Avatar

## Author

Tonika Devi Avanigadda

SE 640 – Foundations of Software Engineering

Midterm Exam – UI-03, Ticket #55

St. Cloud State University

Fall 2026