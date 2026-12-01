package com.tonikadevi.avatartellekynezix.telemetry

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * SE 640 - Project 1: UI-02
 * Real-Time Avatar Telemetry Dashboard
 * Author: Tonika Devi Avanigadda
 * Telemetry source selection interface.
 */

@Composable
fun TelemetryModeSelector(
    currentMode: TelemetryMode,
    onModeChange: (TelemetryMode) -> Unit
) {

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {

        Text(
            text = "TELEMETRY SOURCE",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            if (currentMode == TelemetryMode.MOCK) {
                Button(
                    onClick = {
                        onModeChange(TelemetryMode.MOCK)
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Mock Mode")
                }
            } else {
                OutlinedButton(
                    onClick = {
                        onModeChange(TelemetryMode.MOCK)
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Mock Mode")
                }
            }

            if (currentMode == TelemetryMode.LIVE) {
                Button(
                    onClick = {
                        onModeChange(TelemetryMode.LIVE)
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Live Mode")
                }
            } else {
                OutlinedButton(
                    onClick = {
                        onModeChange(TelemetryMode.LIVE)
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Live Mode")
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = if (currentMode == TelemetryMode.MOCK) {
                "Source: Simulated telemetry"
            } else {
                "Source: Live backend telemetry"
            },
            style = MaterialTheme.typography.bodySmall
        )
    }
}