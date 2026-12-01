package com.tonikadevi.avatartellekynezix.telemetry

import org.junit.Assert.*
import org.junit.Test

/**
 * SE 640 - Project 1: UI-02
 * Author: Tonika Devi Avanigadda
 * Unit tests for the mock telemetry source.
 */

class MockTelemetrySourceTest {

    private val source = MockTelemetrySource()

    @Test
    fun connectionStatusIsConnected() {
        val data = source.generateTelemetry()

        assertEquals(
            ConnectionStatus.CONNECTED,
            data.connectionStatus
        )
    }

    @Test
    fun latencyIsWithinValidRange() {
        repeat(100) {
            val data = source.generateTelemetry()
            assertTrue(data.latencyMs in 20.0..150.0)
        }
    }

    @Test
    fun throughputIsWithinValidRange() {
        repeat(100) {
            val data = source.generateTelemetry()
            assertTrue(data.throughputKbps in 100.0..1000.0)
        }
    }

    @Test
    fun packetLossIsWithinValidRange() {
        repeat(100) {
            val data = source.generateTelemetry()
            assertTrue(data.packetLossPercent in 0.0..5.0)
        }
    }

    @Test
    fun rssiIsWithinValidRange() {
        repeat(100) {
            val data = source.generateTelemetry()
            assertTrue(data.rssiDbm in -90..-40)
        }
    }

    @Test
    fun snrIsWithinValidRange() {
        repeat(100) {
            val data = source.generateTelemetry()
            assertTrue(data.snrDb in 5.0..25.0)
        }
    }

    @Test
    fun warningStatusIsCorrect() {
        repeat(100) {
            val data = source.generateTelemetry()

            val expectedWarning =
                data.packetLossPercent > 3.0 ||
                        data.latencyMs > 120.0

            if (expectedWarning) {
                assertEquals(
                    AvatarStatus.WARNING,
                    data.avatarStatus
                )
            } else {
                assertEquals(
                    AvatarStatus.ACTIVE,
                    data.avatarStatus
                )
            }
        }
    }
}