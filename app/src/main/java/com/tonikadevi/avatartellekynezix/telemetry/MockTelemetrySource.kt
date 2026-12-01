package com.tonikadevi.avatartellekynezix.telemetry

import kotlin.random.Random

/**
 * SE 640 - Project 1: UI-02
 * Real-Time Avatar Telemetry Dashboard
 * Author: Tonika Devi Avanigadda
 * Simulated telemetry data source.
 */

class MockTelemetrySource : TelemetrySource {

    override suspend fun getTelemetry(): TelemetryData {
        return generateTelemetry()
    }

    fun generateTelemetry(): TelemetryData {

        val latency = Random.nextDouble(20.0, 150.0)
        val throughput = Random.nextDouble(100.0, 1000.0)
        val packetLoss = Random.nextDouble(0.0, 5.0)
        val rssi = Random.nextInt(-90, -40)
        val snr = Random.nextDouble(5.0, 25.0)

        val hasWarning = packetLoss > 3.0 || latency > 120.0

        return TelemetryData(
            connectionStatus = ConnectionStatus.CONNECTED,
            latencyMs = latency,
            throughputKbps = throughput,
            packetLossPercent = packetLoss,
            rssiDbm = rssi,
            snrDb = snr,
            avatarStatus = if (hasWarning) {
                AvatarStatus.WARNING
            } else {
                AvatarStatus.ACTIVE
            },
            warningMessage = if (hasWarning) {
                "High latency or packet loss detected"
            } else {
                "No warnings"
            },
            timestamp = System.currentTimeMillis()
        )
    }
}