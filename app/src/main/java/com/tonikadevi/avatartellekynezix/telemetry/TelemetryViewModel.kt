package com.tonikadevi.avatartellekynezix.telemetry

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

/**
 * SE 640 - Project 1: UI-02
 * Real-Time Avatar Telemetry Dashboard
 * Author: Tonika Devi Avanigadda
 */

enum class TelemetryMode {
    MOCK,
    LIVE
}

class TelemetryViewModel : ViewModel() {

    private val mockSource: TelemetrySource =
        MockTelemetrySource()

    private val liveSource: TelemetrySource =
        LiveTelemetrySource()

    private var updateJob: Job? = null
    private var updateCount = 0

    var telemetry by mutableStateOf(TelemetryData())
        private set

    var telemetryMode by mutableStateOf(TelemetryMode.MOCK)
        private set

    fun switchTelemetryMode(mode: TelemetryMode) {

        if (telemetryMode == mode) return

        stopTelemetry()

        telemetryMode = mode

        startTelemetry()
    }

    fun startTelemetry() {

        if (updateJob?.isActive == true) return

        updateJob = viewModelScope.launch {

            while (isActive) {

                telemetry = when (telemetryMode) {

                    TelemetryMode.MOCK -> {
                        getMockTelemetry()
                    }

                    TelemetryMode.LIVE -> {
                        liveSource.getTelemetry()
                    }
                }

                delay(1000L)
            }
        }
    }

    private suspend fun getMockTelemetry(): TelemetryData {

        updateCount++

        return when (updateCount % 20) {

            10, 11 -> TelemetryData(
                connectionStatus = ConnectionStatus.DISCONNECTED,
                avatarStatus = AvatarStatus.IDLE,
                warningMessage = "Connection lost"
            )

            12 -> TelemetryData(
                connectionStatus = ConnectionStatus.CONNECTING,
                avatarStatus = AvatarStatus.IDLE,
                warningMessage = "Reconnecting..."
            )

            18 -> TelemetryData(
                connectionStatus = ConnectionStatus.ERROR,
                avatarStatus = AvatarStatus.ERROR,
                warningMessage = "Communication error"
            )

            else -> mockSource.getTelemetry()
        }
    }

    fun stopTelemetry() {

        updateJob?.cancel()
        updateJob = null
        updateCount = 0

        telemetry = TelemetryData(
            connectionStatus = ConnectionStatus.DISCONNECTED,
            avatarStatus = AvatarStatus.IDLE,
            warningMessage = "Telemetry stopped"
        )
    }

    override fun onCleared() {
        updateJob?.cancel()
        super.onCleared()
    }
}