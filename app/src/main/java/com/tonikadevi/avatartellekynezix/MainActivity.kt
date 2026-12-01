
/*
 * Author: Tonika Devi Avanigadda
 * Course: SE 640 - Foundations of Software Engineering
 * University: St. Cloud State University
 * Assignment: Midterm Exam
 * GitHub Ticket: #55 (UI-03)
 * Description: Integrated Avatar motion and telemetry system
 */

package com.tonikadevi.avatartellekynezix

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

import com.tonikadevi.avatartellekynezix.ui.theme.AvatarTellekynezixTheme

import com.tonikadevi.avatartellekynezix.telemetry.TelemetryDashboard
import com.tonikadevi.avatartellekynezix.telemetry.TelemetryViewModel
import com.tonikadevi.avatartellekynezix.telemetry.TelemetryModeSelector
import com.tonikadevi.avatartellekynezix.telemetry.TelemetryMode
import com.tonikadevi.avatartellekynezix.telemetry.ConnectionStatus

import com.tonikadevi.avatartellekynezix.motion.MotionControlPanel
import com.tonikadevi.avatartellekynezix.motion.MotionViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContent {

            AvatarTellekynezixTheme {

                AvatarHomeScreen()
            }
        }
    }
}

@Composable
fun AvatarHomeScreen() {

    var resetKey by remember {
        mutableIntStateOf(0)
    }

    val telemetryViewModel: TelemetryViewModel =
        viewModel()

    val motionViewModel: MotionViewModel =
        viewModel()

    val motionState by
    motionViewModel.state.collectAsState()

    DisposableEffect(telemetryViewModel) {

        telemetryViewModel.startTelemetry()

        onDispose {
            telemetryViewModel.stopTelemetry()
        }
    }

    DisposableEffect(motionViewModel) {

        onDispose {
            motionViewModel.setSensorEnabled(false)
        }
    }

    Scaffold(

        topBar = {

            Surface(
                color = MaterialTheme.colorScheme.primary
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {

                    Text(
                        text = "Avatar Tellekynezix",
                        color =
                            MaterialTheme.colorScheme.onPrimary,
                        style =
                            MaterialTheme.typography.titleLarge
                    )

                    Text(
                        text = "Motion Synchronization | Ticket #55",
                        color =
                            MaterialTheme.colorScheme.onPrimary,
                        style =
                            MaterialTheme.typography.bodySmall
                    )
                }
            }
        }

    ) { innerPadding ->

        Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),

            horizontalAlignment =
                Alignment.CenterHorizontally,

            verticalArrangement =
                Arrangement.Top
        ) {

            Text(
                text = "AVATAR CONTROL SYSTEM",
                style =
                    MaterialTheme.typography.headlineSmall
            )

            Spacer(
                modifier = Modifier.height(12.dp)
            )

            Text(
                text = "3D Avatar Viewer",
                style =
                    MaterialTheme.typography.titleLarge
            )

            Spacer(
                modifier = Modifier.height(8.dp)
            )

            // Synchronize the 3D Avatar with
            // the latest accepted motion command.

            Box(

                modifier = Modifier
                    .fillMaxWidth()
                    .height(280.dp),

                contentAlignment = Alignment.Center
            ) {

                Avatar3DViewer(
                    resetKey = resetKey,
                    motionCommand = motionState.command
                )
            }

            Spacer(
                modifier = Modifier.height(8.dp)
            )

            Text(
                text = "Motion Source: " +
                        motionState.command.source.name,

                style =
                    MaterialTheme.typography.bodyMedium
            )

            Text(
                text = "Command Sequence: " +
                        motionState.command.sequenceNumber,

                style =
                    MaterialTheme.typography.bodySmall
            )

            Spacer(
                modifier = Modifier.height(8.dp)
            )

            Button(
                onClick = {

                    motionViewModel.resetMotion()

                    resetKey++
                }
            ) {

                Text("Reset View")
            }

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            // Midterm Exam - Ticket #55
            // Multimodal motion control dashboard.

            MotionControlPanel(
                viewModel = motionViewModel
            )

            Spacer(
                modifier = Modifier.height(20.dp)
            )

            HorizontalDivider()

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            // Existing Avatar information from Lab 3
            // and Project 1.

            Card(

                modifier = Modifier.fillMaxWidth(),

                colors = CardDefaults.cardColors(
                    containerColor =
                        MaterialTheme.colorScheme.surfaceVariant
                )
            ) {

                Column(
                    modifier = Modifier.padding(12.dp)
                ) {

                    Text(
                        text = "AVATAR INFORMATION",
                        style =
                            MaterialTheme.typography.titleMedium
                    )

                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )

                    Text("Model: CesiumMan.glb")

                    Text(
                        "Rendering Engine: SceneView / Filament"
                    )

                    Text("Motion Target: Simulated 3D Avatar")

                    Text(
                        text = "Backend Connection: " +

                                if (
                                    telemetryViewModel.telemetryMode ==
                                    TelemetryMode.MOCK
                                ) {

                                    "Simulated (" +
                                            telemetryViewModel
                                                .telemetry
                                                .connectionStatus
                                                .name +
                                            ")"

                                } else {

                                    when (
                                        telemetryViewModel
                                            .telemetry
                                            .connectionStatus
                                    ) {

                                        ConnectionStatus.CONNECTED ->
                                            "Online"

                                        ConnectionStatus.CONNECTING ->
                                            "Connecting..."

                                        ConnectionStatus.DISCONNECTED ->
                                            "Offline"

                                        ConnectionStatus.ERROR ->
                                            "Connection Error"
                                    }
                                }
                    )
                }
            }

            Spacer(
                modifier = Modifier.height(20.dp)
            )

            HorizontalDivider()

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            // Project 1 - Ticket #54
            // Existing real-time telemetry functionality.

            TelemetryModeSelector(

                currentMode =
                    telemetryViewModel.telemetryMode,

                onModeChange = {

                    telemetryViewModel.switchTelemetryMode(it)
                }
            )

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            TelemetryDashboard(
                telemetry = telemetryViewModel.telemetry
            )

            Spacer(
                modifier = Modifier.height(24.dp)
            )
        }
    }
}
