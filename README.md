# Avatar Tellekynezix - Android Control System and CI/CD Pipeline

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


---

# Final Exam - UI-04: Automated Android CI/CD Pipeline

## 24. Final Exam Overview

The Final Exam implementation extends the Avatar Tellekynezix Android application with an automated Continuous Integration and Continuous Delivery pipeline using GitHub Actions.

The pipeline automates source code validation, unit testing, Android Lint, application packaging, secure release signing, signature verification, Android App Bundle validation, artifact distribution, and versioned GitHub release publication.

The implementation preserves the functionality developed during the previous assignments.

| Assignment | Engineering Ticket | Implementation |
|---|---|---|
| Lab 3 | UI-01 | Interactive 3D Avatar visualization |
| Project 1 | UI-02 | Real-time telemetry dashboard |
| Midterm Exam | UI-03 | Multimodal input and motion synchronization |
| Final Exam | UI-04 | Automated Android CI/CD pipeline |

## 25. Final Exam Objectives

- Automate Android application builds.
- Execute unit tests automatically.
- Perform Android Lint analysis.
- Generate debug APK artifacts.
- Generate signed release APK and AAB packages.
- Protect signing credentials using GitHub Secrets.
- Verify APK and AAB signatures.
- Validate Android App Bundle structure using Bundletool.
- Publish versioned GitHub releases automatically.
- Preserve previous application functionality.
- Validate the signed release application on an Android emulator.

## 26. Repository Information

Repository:

https://github.com/TonikaDevi/AvatarTellekynezix-Android

Primary branch: main

Release version: v1.0.0

Release commit: 0887b25

Release page:

https://github.com/TonikaDevi/AvatarTellekynezix-Android/releases/tag/v1.0.0

GitHub Actions:

https://github.com/TonikaDevi/AvatarTellekynezix-Android/actions

## 27. CI/CD Project Structure

    AvatarTellekynezix/
    |-- .github/
    |   |-- workflows/
    |       |-- android-ci.yml
    |       |-- android-release.yml
    |-- app/
    |-- backend/
    |-- gradle/
    |-- .gitignore
    |-- build.gradle.kts
    |-- gradle.properties
    |-- gradlew
    |-- gradlew.bat
    |-- settings.gradle.kts
    |-- README.md

The existing motion, telemetry, visualization, and testing modules remain part of the application.

## 28. CI/CD Architecture

    Developer Source Code
             |
             v
       GitHub Repository
             |
             v
       GitHub Actions CI
             |
             v
       Environment Setup
             |
             v
         Unit Tests
             |
             v
         Android Lint
             |
             v
        Debug APK Build
             |
             v
       Validation Artifacts

Release workflow:

    Manual Trigger or Version Tag
             |
             v
       Environment Setup
             |
             v
       Unit Tests and Lint
             |
             v
       Secure Signing Setup
             |
             v
       Signed APK and AAB
             |
             v
       Signature Verification
             |
             v
       Bundletool Validation
             |
             v
       Artifact Upload
             |
             v
       GitHub Release Publication
       (Version Tag Trigger Only)

The release publication job depends on successful completion of the release build and validation job.

## 29. Continuous Integration Workflow

Workflow file:

    .github/workflows/android-ci.yml

The CI workflow prepares the Android build environment and executes automated validation.

The workflow includes:

- Source code checkout.
- Java environment configuration.
- Android SDK configuration.
- Android SDK Platform 37 installation.
- Gradle configuration.
- Gradle execution permission setup.
- Build environment verification.
- Automated unit testing.
- Android Lint analysis.
- Debug APK generation.
- Build artifact distribution.

The CI workflow provides early feedback when source code or build configuration changes introduce problems.

## 30. Continuous Delivery Workflow

Workflow file:

    .github/workflows/android-release.yml

Workflow name:

    Android Release Pipeline

Supported triggers:

- Manual workflow execution on the main branch.
- Push of a version tag beginning with v.

The release workflow contains two jobs:

1. Build and Verify Signed Android Release.
2. Publish GitHub Release.

The publication job executes only for version-tag triggers and only after successful release validation.

Manual workflow execution generates and validates release artifacts without automatically publishing a GitHub release.

## 31. CI/CD Build Environment

| Component | Configuration |
|---|---|
| CI/CD platform | GitHub Actions |
| Hosted runner | ubuntu-latest |
| Java distribution | Eclipse Temurin |
| Java version | 25 |
| Gradle version | 9.6.0 |
| Android SDK platform | android-37.0 |
| Android command-line tools | 14742923 |
| Android SDK channel | 3 |
| Bundletool version | 1.18.1 |
| APK signature verification | apksigner |
| AAB signature verification | jarsigner |
| Release distribution | GitHub Releases |
| Artifact retention | 14 days |

The hosted Linux runner provides an automated build environment independent of the local Windows development computer.

## 32. Secure Android Release Signing

Android release signing credentials are stored using GitHub Actions repository secrets.

The following secrets are configured:

- ANDROID_KEYSTORE_BASE64
- ANDROID_KEYSTORE_PASSWORD
- ANDROID_KEY_ALIAS
- ANDROID_KEY_PASSWORD

The Base64-encoded keystore is decoded into a temporary runner directory during release execution.

Base64 is an encoding mechanism, not encryption. Credential protection is provided by GitHub Secrets and restricted workflow access.

The workflow checks that all required signing secrets are available before generating release packages.

The temporary keystore is created with restricted file permissions.

Signing credentials are supplied to Gradle through environment variables.

The temporary keystore is removed after workflow execution, including when earlier steps fail.

Private signing credentials must not be committed to the repository or included in submission archives.

## 33. Automated Release Build

The release workflow executes:

    ./gradlew assembleRelease bundleRelease --stacktrace --no-configuration-cache

Generated APK:

    app/build/outputs/apk/release/app-release.apk

Generated Android App Bundle:

    app/build/outputs/bundle/release/app-release.aab

The APK is used for direct Android installation and runtime testing.

The AAB is an Android publishing format suitable for distribution workflows that generate device-specific APK packages.

The project does not claim publication to Google Play.

## 34. APK Signature Verification

The release workflow locates the Android SDK apksigner executable and verifies the signed APK.

Verification command:

    apksigner verify --verbose --print-certs app-release.apk

The workflow checks that the expected APK exists before verification.

The APK signature verification step completed successfully during the release pipeline execution.

## 35. AAB Signature Verification

The Android App Bundle signature is checked using jarsigner.

Verification command:

    jarsigner -verify -verbose -certs app-release.aab

The workflow records the verification output and checks for the message:

    jar verified

The verification step completed successfully.

The verification output included certificate and archive consistency warnings. These warnings did not prevent the workflow from completing.

Successful signature verification does not establish that every possible security or archive compatibility issue has been eliminated.

## 36. Android App Bundle Validation

An additional validation step was implemented using Google Bundletool version 1.18.1.

Validation command:

    java -jar bundletool.jar validate --bundle=app-release.aab

Bundletool examines the Android App Bundle structure and module contents.

The validation step completed successfully with the following workflow message:

    Android App Bundle validation completed successfully.

A Protobuf-related sun.misc.Unsafe deprecation warning appeared during execution but did not prevent validation.

Bundletool structural validation complements signature verification rather than replacing it.

## 37. Automated Artifact Distribution

The release workflow uploads three artifact collections:

| Artifact | Purpose |
|---|---|
| AvatarTellekynezix-release-APK | Signed Android APK |
| AvatarTellekynezix-release-AAB | Signed Android App Bundle |
| release-validation-reports | Unit test and Android Lint reports |

The configured GitHub Actions artifact retention period is 14 days.

Validation reports are uploaded using an always-execute condition so available diagnostic information can be retained when earlier steps fail.

## 38. Versioned Release Publication

The first versioned release was created using an annotated Git tag.

Commands:

    git tag -a v1.0.0 -m "Avatar Tellekynezix v1.0.0 - SE640 Final Exam UI-04"
    git push origin v1.0.0

The tag push triggered the Android Release Pipeline.

After successful application building, signing, and validation, the publication job automatically created the GitHub release.

Release title:

    Avatar Tellekynezix v1.0.0

The release was published by github-actions rather than manually uploading the application packages.

## 39. Published Release Assets

| Asset | Size |
|---|---:|
| app-release.apk | 25.3 MB |
| app-release.aab | 16.1 MB |
| Source code (ZIP) | GitHub-generated archive |
| Source code (TAR.GZ) | GitHub-generated archive |

GitHub displayed SHA-256 digest information for the uploaded APK and AAB assets.

The signed APK was downloaded and installed on the Pixel 6 API 35 emulator.

## 40. Final Exam Workflow Results

| Validation Activity | Result |
|---|---|
| Continuous integration workflow | Passed |
| Automated unit test task | Passed |
| Android Lint task | Passed |
| Signed APK generation | Passed |
| Signed AAB generation | Passed |
| APK signature verification | Passed |
| AAB signature verification | Passed |
| Bundletool validation | Passed |
| Release artifact upload | Passed |
| Version tag trigger | Passed |
| Automated GitHub release publication | Passed |

Observed version-tag workflow results:

- Workflow status: Success.
- Release version: v1.0.0.
- Total workflow duration: 2 minutes and 21 seconds.
- Build and verification job: 2 minutes and 2 seconds.
- Release publication job: 13 seconds.
- Uploaded artifact collections: 3.

The latest successful CI run associated with the Bundletool validation change completed in 1 minute and 28 seconds.

The manual release validation workflow completed in 2 minutes and 25 seconds.

## 41. Signed Release Installation

The release APK was downloaded from GitHub Releases.

An existing debug installation used a different signing certificate, resulting in:

    INSTALL_FAILED_UPDATE_INCOMPATIBLE

Android correctly prevented an incompatible application update.

The existing debug application was uninstalled before installing the signed release.

PowerShell commands:

    & "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe" uninstall com.tonikadevi.avatartellekynezix

    & "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe" install "C:\Users\tonik\OneDrive\Desktop\se640\app-release.apk"

Installation result:

    Performing Streamed Install
    Success

The file path should be adjusted according to the location of the downloaded APK.

Uninstalling an existing application removes its locally stored application data.

## 42. Signed Release Application Launch

The installed release application was launched using Android Debug Bridge.

    & "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe" shell am start -n com.tonikadevi.avatartellekynezix/.MainActivity

The application successfully launched on the Pixel 6 API 35 emulator.

The 3D Avatar viewer, motion controls, sensor configuration, and telemetry dashboard remained accessible.

## 43. Signed Release Runtime Validation

| Validation Scenario | Result |
|---|---|
| Release APK installation | Passed |
| Release application launch | Passed |
| 3D Avatar rendering | Passed |
| Reset View operation | Passed |
| Accelerometer availability | Passed |
| Gyroscope availability | Passed |
| Sensor mode activation | Passed |
| Gyroscope command processing | Passed |
| Mock telemetry functionality | Passed |
| Changing mock telemetry values | Passed |
| Backend error display | Passed |
| Successful release Live Mode connection | Not verified |

The release application displayed increasing motion command sequence numbers while gyroscope input was active.

Observed command sequence numbers included 424 and 593.

The signed release retained the core functionality implemented during the previous assignments.

## 44. Release Telemetry Observations

| Measurement | Observation 1 | Observation 2 |
|---|---:|---:|
| Latency | 42.7 ms | 46.0 ms |
| Throughput | 536.9 kbps | 173.5 kbps |
| Packet loss | 0.7% | 0.5% |
| RSSI | -47 dBm | -86 dBm |
| SNR | 5.6 dB | 16.2 dB |
| Connection status | CONNECTED | CONNECTED |
| Avatar status | ACTIVE | ACTIVE |
| System warnings | No warnings | No warnings |

These measurements were generated by the mock telemetry source and do not represent physical network measurements.

Live Mode displayed an ERROR connection status, unavailable measurements, and a backend retry warning.

This confirms error-state presentation in the release application but does not establish successful release backend connectivity.

## 45. Development Challenges and Resolutions

### Android SDK Configuration

Initial CI executions encountered Android SDK configuration problems.

The workflow was updated to use the appropriate Android command-line tools and Android SDK Platform 37 package identifier.

### Gradle Plugin Compatibility

A redundant Foojay plugin dependency was removed to improve CI compatibility.

Subsequent CI workflow executions completed successfully.

### Release Signature Compatibility

Android rejected installation over an existing application signed with a different certificate.

The previous debug installation was removed before installing the signed release APK.

### Android App Bundle Validation

Bundletool validation was added to complement the existing AAB signature verification.

The updated workflow successfully validated the Android App Bundle.

### Java Dependency Warnings

Protobuf-related deprecation warnings appeared during Bundletool execution.

These warnings did not prevent successful release validation.

## 46. Reproducing the CI/CD Pipeline

### Continuous Integration

1. Clone the GitHub repository.
2. Open the project in Android Studio.
3. Synchronize Gradle.
4. Make the required source code changes.
5. Commit the changes.
6. Push the changes to the configured repository branch.
7. Open GitHub Actions.
8. Inspect the Android CI Pipeline results.

### Manual Release Validation

1. Configure the required GitHub Actions signing secrets.
2. Open the repository Actions tab.
3. Select Android Release Pipeline.
4. Select Run workflow.
5. Select the main branch.
6. Start the workflow.
7. Review the build and validation results.
8. Download the generated artifacts.

### Publishing a New Release

Create a new unused version tag after validating the source code.

Example:

    git tag -a v1.0.1 -m "Avatar Tellekynezix v1.0.1"
    git push origin v1.0.1

The version-tag trigger initiates release validation and automatic GitHub release publication.

The example version should only be created when a new release is required.

## 47. Security Practices and Limitations

- Signing credentials are stored using GitHub Secrets.
- The private release keystore is not intended for source control.
- Temporary signing files are removed after workflow execution.
- The default workflow permission is contents: read.
- The release publication job receives contents: write permission.
- Release publication depends on successful build and validation.
- The existing local automated test suite contains 34 previously passed tests.
- The CI/CD workflow executes unit tests and Android Lint.
- Instrumented emulator tests were previously executed locally and are not claimed as automated release workflow tests.
- Runtime release validation was performed on an Android emulator.
- Physical Android device testing was not performed.
- Physical robotic hardware was not connected.
- Successful Live Mode backend connectivity was not verified in the signed release.
- Production backend communication should use HTTPS and authentication.
- The application has not been published to Google Play.
- Additional dependency scanning and security testing would improve production readiness.

## 48. Future Enhancements

- Automated emulator-based instrumentation testing in CI.
- Automated release installation smoke tests.
- Dependency vulnerability scanning.
- Software Bill of Materials generation.
- Artifact provenance and attestation.
- Automated release checksum verification.
- Protected release environments and approval policies.
- Secure HTTPS backend integration.
- Physical Android device testing.
- Physical Avatar hardware integration.
- Google Play deployment automation.

## 49. Final Exam Conclusion

The UI-04 implementation establishes an automated Android CI/CD pipeline for the Avatar Tellekynezix application.

GitHub Actions successfully automated unit testing, Android Lint, release package generation, secure signing, signature verification, Android App Bundle validation, artifact distribution, and versioned release publication.

The v1.0.0 release was automatically published with signed APK and AAB packages.

The downloaded release APK was successfully installed and launched on the Pixel 6 API 35 emulator.

Runtime validation demonstrated that the existing 3D visualization, motion processing, mock telemetry, and backend error presentation remained functional.

The implementation provides a reproducible foundation for future Android application releases and additional production deployment capabilities.

## 50. Final Exam References

Android Developers. (n.d.). Sign your app. https://developer.android.com/studio/publish/app-signing

Android Developers. (n.d.). Build your app from the command line. https://developer.android.com/build/building-cmdline

Android Developers. (n.d.). apksigner. https://developer.android.com/tools/apksigner

Android Developers. (n.d.). bundletool. https://developer.android.com/tools/bundletool

GitHub. (n.d.). Understanding GitHub Actions. https://docs.github.com/en/actions/about-github-actions/understanding-github-actions

GitHub. (n.d.). Using secrets in GitHub Actions. https://docs.github.com/en/actions/security-for-github-actions/security-guides/using-secrets-in-github-actions

GitHub. (n.d.). Storing and sharing data from a workflow. https://docs.github.com/en/actions/using-workflows/storing-workflow-data-as-artifacts

GitHub. (n.d.). Managing releases in a repository. https://docs.github.com/en/repositories/releasing-projects-on-github/managing-releases-in-a-repository

Gradle. (n.d.). Gradle user manual. https://docs.gradle.org/current/userguide/userguide.html

Google. (n.d.). Bundletool. GitHub. https://github.com/google/bundletool

## Final Exam Author

Tonika Devi Avanigadda

SE 640 - Foundations of Software Engineering

Final Exam - Engineering Ticket UI-04

Instructor: Dr. Adriano Cavalcanti

St. Cloud State University

Fall 2026
