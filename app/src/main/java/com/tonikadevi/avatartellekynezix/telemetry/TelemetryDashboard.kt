
package com.tonikadevi.avatartellekynezix.telemetry

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import java.util.Locale

/**
 * SE 640 - Project 1: UI-02
 * Real-Time Avatar Telemetry Dashboard
 *
 * Author: Tonika Devi Avanigadda
 *
 * Displays simulated telemetry measurements,
 * connection status, system state, and warnings.
 *
 * Unavailable measurements are shown as N/A
 * during disconnected, connecting, or error states.
 */

@Composable
fun TelemetryDashboard(
    telemetry: TelemetryData,
    modifier: Modifier = Modifier
) {
    val isConnected =
        telemetry.connectionStatus == ConnectionStatus.CONNECTED

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text(
            text = "REAL-TIME TELEMETRY",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

     //   Text(
       //     text = "Source: Simulated telemetry",
         //   style = MaterialTheme.typography.bodySmall
        //)

        // Connection Status
        TelemetryCard(
            title = "Connection Status",
            value = telemetry.connectionStatus.name,
            valueColor = when (telemetry.connectionStatus) {
                ConnectionStatus.CONNECTED ->
                    Color(0xFF2E7D32)

                ConnectionStatus.CONNECTING ->
                    Color(0xFFEF6C00)

                ConnectionStatus.DISCONNECTED ->
                    Color.Gray

                ConnectionStatus.ERROR ->
                    Color.Red
            }
        )

        // Latency and Throughput
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            TelemetryCard(
                title = "Latency",
                value = if (isConnected) {
                    formatValue(telemetry.latencyMs, "ms")
                } else {
                    "N/A"
                },
                modifier = Modifier.weight(1f)
            )

            TelemetryCard(
                title = "Throughput",
                value = if (isConnected) {
                    formatValue(telemetry.throughputKbps, "kbps")
                } else {
                    "N/A"
                },
                modifier = Modifier.weight(1f)
            )
        }

        // Packet Loss and RSSI
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            TelemetryCard(
                title = "Packet Loss",
                value = if (isConnected) {
                    formatValue(
                        telemetry.packetLossPercent, "%"
                    )
                } else {
                    "N/A"
                },
                modifier = Modifier.weight(1f)
            )

            TelemetryCard(
                title = "RSSI",
                value = if (isConnected) {
                    "${telemetry.rssiDbm} dBm"
                } else {
                    "N/A"
                },
                modifier = Modifier.weight(1f)
            )
        }

        // Signal-to-Noise Ratio
        TelemetryCard(
            title = "Signal-to-Noise Ratio",
            value = if (isConnected) {
                formatValue(telemetry.snrDb, "dB")
            } else {
                "N/A"
            }
        )

        // Avatar System Status
        TelemetryCard(
            title = "Avatar System Status",
            value = telemetry.avatarStatus.name,
            valueColor = when (telemetry.avatarStatus) {
                AvatarStatus.ACTIVE ->
                    Color(0xFF2E7D32)

                AvatarStatus.WARNING ->
                    Color(0xFFEF6C00)

                AvatarStatus.ERROR ->
                    Color.Red

                AvatarStatus.IDLE ->
                    Color.Gray
            }
        )

        // System Warnings
        TelemetryCard(
            title = "System Warnings",
            value = telemetry.warningMessage,
            valueColor = when {
                telemetry.connectionStatus == ConnectionStatus.ERROR ||
                        telemetry.avatarStatus == AvatarStatus.ERROR ->
                    Color.Red

                telemetry.avatarStatus == AvatarStatus.WARNING ->
                    Color(0xFFC62828)

                telemetry.connectionStatus == ConnectionStatus.DISCONNECTED ->
                    Color(0xFFEF6C00)

                telemetry.connectionStatus == ConnectionStatus.CONNECTING ->
                    Color(0xFFEF6C00)

                else ->
                    MaterialTheme.colorScheme.onSurface
            }
        )
    }
}

/**
 * Formats numerical telemetry measurements.
 */
private fun formatValue(
    value: Double,
    unit: String
): String {
    return String.format(
        Locale.US,
        "%.1f %s",
        value,
        unit
    )
}

/**
 * Reusable card for displaying telemetry information.
 */
@Composable
private fun TelemetryCard(
    title: String,
    value: String,
    modifier: Modifier = Modifier,
    valueColor: Color = MaterialTheme.colorScheme.primary
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium
            )

            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = valueColor
            )
        }
    }
}
