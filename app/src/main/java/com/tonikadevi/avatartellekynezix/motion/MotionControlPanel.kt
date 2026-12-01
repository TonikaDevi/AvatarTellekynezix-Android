
/*
 * Author: Tonika Devi Avanigadda
 * Course: SE 640 - Foundations of Software Engineering
 * University: St. Cloud State University
 * Assignment: Midterm Exam
 * GitHub Ticket: #55 (UI-03)
 * Description: Multimodal motion control dashboard
 */

package com.tonikadevi.avatartellekynezix.motion

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun MotionControlPanel(
    viewModel: MotionViewModel,
    modifier: Modifier = Modifier
) {

    val state by viewModel.state.collectAsState()
    val command = state.command

    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor =
                MaterialTheme.colorScheme.surfaceVariant
        )
    ) {

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            Text(
                text = "Avatar Motion Controls",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Multimodal Input | Ticket #55",
                style = MaterialTheme.typography.bodySmall
            )

            HorizontalDivider()

            Text(
                text = "Sensor Configuration",
                fontWeight = FontWeight.Bold
            )

            SensorStatus(
                name = "Accelerometer",
                available = state.accelerometerAvailable
            )

            SensorStatus(
                name = "Gyroscope",
                available = state.gyroscopeAvailable
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement =
                    Arrangement.SpaceBetween
            ) {

                Text("Enable Motion Sensors")

                Switch(
                    checked = state.sensorEnabled,
                    onCheckedChange = {
                        viewModel.setSensorEnabled(it)
                    },
                    enabled =
                        state.accelerometerAvailable ||
                                state.gyroscopeAvailable
                )
            }

            Text(
                text = if (state.sensorEnabled) {
                    "Sensor and actuator control mode"
                } else {
                    "Manual touchscreen control mode"
                },
                color = MaterialTheme.colorScheme.primary
            )

            HorizontalDivider()

            Text(
                text = "Touchscreen Controls",
                fontWeight = FontWeight.Bold
            )

            MotionSlider(
                label = "Pitch",
                value = command.pitch,
                enabled = !state.sensorEnabled,
                onValueChange = viewModel::updatePitch,
                onFinished = viewModel::finishTouch
            )

            MotionSlider(
                label = "Yaw",
                value = command.yaw,
                enabled = !state.sensorEnabled,
                onValueChange = viewModel::updateYaw,
                onFinished = viewModel::finishTouch
            )

            MotionSlider(
                label = "Roll",
                value = command.roll,
                enabled = !state.sensorEnabled,
                onValueChange = viewModel::updateRoll,
                onFinished = viewModel::finishTouch
            )

            MotionSlider(
                label = "Secondary Actuator",
                value = command.actuator,
                enabled = true,
                onValueChange = viewModel::updateActuator,
                onFinished = viewModel::finishTouch
            )

            Button(
                onClick = viewModel::resetMotion,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Reset Motion")
            }

            HorizontalDivider()

            Text(
                text = "Motion Command Monitor",
                fontWeight = FontWeight.Bold
            )

            MotionInfoRow(
                label = "Input Source",
                value = command.source.name
            )

            MotionInfoRow(
                label = "Sequence Number",
                value = command.sequenceNumber.toString()
            )

            MotionInfoRow(
                label = "Timestamp",
                value = formatMotionTimestamp(
                    command.timestamp
                )
            )

            MotionInfoRow(
                label = "Commands Generated",
                value = state.commandsSent.toString()
            )

            MotionInfoRow(
                label = "Rate-Limited Commands",
                value = state.commandsDropped.toString()
            )

            MotionInfoRow(
                label = "Regular Command Limit",
                value = "10 Hz"
            )

            MotionInfoRow(
                label = "Normalized Range",
                value = "-1.0 to +1.0"
            )

            Text(
                text = "Status: " +
                        state.synchronizationStatus,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun MotionSlider(
    label: String,
    value: Float,
    enabled: Boolean,
    onValueChange: (Float) -> Unit,
    onFinished: () -> Unit
) {

    var dragging by remember {
        mutableStateOf(false)
    }

    var localValue by remember {
        mutableStateOf(value)
    }

    LaunchedEffect(value, enabled) {
        if (!dragging || !enabled) {
            localValue = value
        }
    }

    Column {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement =
                Arrangement.SpaceBetween
        ) {

            Text(label)

            Text(
                text = String.format(
                    Locale.US,
                    "%.2f",
                    if (dragging && enabled) {
                        localValue
                    } else {
                        value
                    }
                ),
                fontWeight = FontWeight.Bold
            )
        }

        Slider(
            value = if (dragging && enabled) {
                localValue
            } else {
                value
            },
            onValueChange = {
                dragging = true
                localValue = it
                onValueChange(it)
            },
            onValueChangeFinished = {
                onFinished()
                dragging = false
            },
            valueRange = -1f..1f,
            enabled = enabled
        )
    }
}

@Composable
private fun SensorStatus(
    name: String,
    available: Boolean
) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement =
            Arrangement.SpaceBetween
    ) {

        Text(name)

        Text(
            text = if (available) {
                "Available"
            } else {
                "Unavailable"
            },
            color = if (available) {
                Color(0xFF2E7D32)
            } else {
                MaterialTheme.colorScheme.error
            },
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun MotionInfoRow(
    label: String,
    value: String
) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement =
            Arrangement.SpaceBetween
    ) {

        Text(
            text = label,
            modifier = Modifier.weight(1f),
            style = MaterialTheme.typography.bodySmall
        )

        Text(
            text = value,
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Bold
        )
    }
}

private fun formatMotionTimestamp(
    timestamp: Long
): String {

    return SimpleDateFormat(
        "HH:mm:ss.SSS",
        Locale.US
    ).format(Date(timestamp))
}
