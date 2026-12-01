package com.tonikadevi.avatartellekynezix.telemetry

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * SE 640 - Project 1: UI-02
 * Real-Time Avatar Telemetry Dashboard
 * Author: Tonika Devi Avanigadda
 *
 * Automated UI tests for the telemetry dashboard.
 */

@RunWith(AndroidJUnit4::class)
class TelemetryDashboardTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun dashboardHeadingIsDisplayed() {

        composeTestRule.setContent {
            TelemetryDashboard(
                telemetry = TelemetryData()
            )
        }

        composeTestRule
            .onNodeWithText("REAL-TIME TELEMETRY")
            .assertIsDisplayed()
    }

    @Test
    fun connectedStatusIsDisplayed() {

        composeTestRule.setContent {
            TelemetryDashboard(
                telemetry = TelemetryData(
                    connectionStatus = ConnectionStatus.CONNECTED,
                    avatarStatus = AvatarStatus.ACTIVE
                )
            )
        }

        composeTestRule
            .onNodeWithText("CONNECTED")
            .assertIsDisplayed()
    }

    @Test
    fun telemetryMeasurementsAreDisplayed() {

        composeTestRule.setContent {
            TelemetryDashboard(
                telemetry = TelemetryData(
                    connectionStatus = ConnectionStatus.CONNECTED,
                    latencyMs = 75.5,
                    throughputKbps = 500.0,
                    packetLossPercent = 1.5,
                    rssiDbm = -65,
                    snrDb = 15.0,
                    avatarStatus = AvatarStatus.ACTIVE
                )
            )
        }

        composeTestRule.onNodeWithText("75.5 ms").assertExists()
        composeTestRule.onNodeWithText("500.0 kbps").assertExists()
        composeTestRule.onNodeWithText("1.5 %").assertExists()
        composeTestRule.onNodeWithText("-65 dBm").assertExists()
        composeTestRule.onNodeWithText("15.0 dB").assertExists()
    }

    @Test
    fun disconnectedMeasurementsShowNA() {

        composeTestRule.setContent {
            TelemetryDashboard(
                telemetry = TelemetryData(
                    connectionStatus = ConnectionStatus.DISCONNECTED,
                    avatarStatus = AvatarStatus.IDLE,
                    warningMessage = "Connection lost"
                )
            )
        }

        composeTestRule
            .onNodeWithText("DISCONNECTED")
            .assertIsDisplayed()

        composeTestRule
            .onAllNodesWithText("N/A")
            .assertCountEquals(5)
    }

    @Test
    fun errorWarningIsDisplayed() {

        composeTestRule.setContent {
            TelemetryDashboard(
                telemetry = TelemetryData(
                    connectionStatus = ConnectionStatus.ERROR,
                    avatarStatus = AvatarStatus.ERROR,
                    warningMessage =
                        "Backend unavailable. Retrying connection..."
                )
            )
        }

        composeTestRule
            .onAllNodesWithText("ERROR")
            .assertCountEquals(2)

        composeTestRule
            .onNodeWithText(
                "Backend unavailable. Retrying connection..."
            )
            .assertExists()
    }

    @Test
    fun warningStatusIsDisplayed() {

        composeTestRule.setContent {
            TelemetryDashboard(
                telemetry = TelemetryData(
                    connectionStatus = ConnectionStatus.CONNECTED,
                    latencyMs = 135.0,
                    packetLossPercent = 4.5,
                    avatarStatus = AvatarStatus.WARNING,
                    warningMessage =
                        "High latency or packet loss detected"
                )
            )
        }

        composeTestRule
            .onNodeWithText("WARNING")
            .assertExists()

        composeTestRule
            .onNodeWithText(
                "High latency or packet loss detected"
            )
            .assertExists()
    }
}