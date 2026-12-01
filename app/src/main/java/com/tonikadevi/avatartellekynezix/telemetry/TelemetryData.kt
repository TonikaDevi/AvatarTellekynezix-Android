
package com.tonikadevi.avatartellekynezix.telemetry

/**
 * SE 640 - Project 1: UI-02
 * Real-Time Avatar Telemetry Dashboard
 *
 * Author: Tonika Devi Avanigadda
 */

// Represents the connection status of the Avatar.
enum class ConnectionStatus {
    CONNECTED,
    DISCONNECTED,
    CONNECTING,
    ERROR
}

// Represents the operational state of the Avatar.
enum class AvatarStatus {
    IDLE,
    ACTIVE,
    WARNING,
    ERROR
}

// Stores the telemetry measurements.
data class TelemetryData(
    val connectionStatus: ConnectionStatus = ConnectionStatus.DISCONNECTED,
    val latencyMs: Double = 0.0,
    val throughputKbps: Double = 0.0,
    val packetLossPercent: Double = 0.0,
    val rssiDbm: Int = -100,
    val snrDb: Double = 0.0,
    val avatarStatus: AvatarStatus = AvatarStatus.IDLE,
    val warningMessage: String = "No warnings",
    val timestamp: Long = System.currentTimeMillis()
)
