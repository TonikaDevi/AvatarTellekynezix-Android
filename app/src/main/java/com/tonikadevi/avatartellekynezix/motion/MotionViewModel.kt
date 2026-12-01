
/*
 * Author: Tonika Devi Avanigadda
 * Course: SE 640 - Foundations of Software Engineering
 * University: St. Cloud State University
 * Assignment: Midterm Exam
 * GitHub Ticket: #55 (UI-03)
 * Description: Multimodal motion state management
 */

package com.tonikadevi.avatartellekynezix.motion

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class MotionViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val controller = MotionController()

    private val _state = MutableStateFlow(MotionState())

    val state: StateFlow<MotionState> =
        _state.asStateFlow()

    private var pitch = 0f
    private var yaw = 0f
    private var roll = 0f
    private var actuator = 0f

    private var previousGyroscopeTime: Long? = null

    private val sensorManager = MotionSensorManager(
        context = application,
        onAccelerometer = ::handleAccelerometer,
        onGyroscope = ::handleGyroscope
    )

    init {
        _state.value = _state.value.copy(
            accelerometerAvailable =
                sensorManager.accelerometerAvailable,
            gyroscopeAvailable =
                sensorManager.gyroscopeAvailable
        )
    }

    fun setSensorEnabled(enabled: Boolean) {

        previousGyroscopeTime = null

        if (enabled) {

            val started = sensorManager.start()

            _state.value = _state.value.copy(
                sensorEnabled = started,
                synchronizationStatus =
                    if (started) {
                        "Sensors active"
                    } else {
                        "Sensors unavailable"
                    }
            )

        } else {

            sensorManager.stop()

            _state.value = _state.value.copy(
                sensorEnabled = false,
                synchronizationStatus = "Touchscreen mode"
            )
        }
    }

    fun updatePitch(value: Float) {
        pitch = controller.normalize(value, 1f)
        sendTouchCommand()
    }

    fun updateYaw(value: Float) {
        yaw = controller.normalize(value, 1f)
        sendTouchCommand()
    }

    fun updateRoll(value: Float) {
        roll = controller.normalize(value, 1f)
        sendTouchCommand()
    }

    fun updateActuator(value: Float) {
        actuator = controller.normalize(value, 1f)
        sendTouchCommand()
    }

    fun sendTouchCommand() {

        val command = controller.fromTouch(
            pitch = pitch,
            yaw = yaw,
            roll = roll,
            actuator = actuator
        )

        publishCommand(command)
    }

    fun finishTouch() {

        val command = controller.createCommand(
            pitch = pitch,
            yaw = yaw,
            roll = roll,
            actuator = actuator,
            source = MotionInputSource.TOUCHSCREEN,
            force = true
        )

        publishCommand(command)
    }

    private fun handleAccelerometer(
        x: Float,
        y: Float,
        z: Float
    ) {

        if (!_state.value.sensorEnabled) return

        pitch = controller.normalize(y, 9.81f)
        roll = controller.normalize(x, 9.81f)

        val command = controller.fromAccelerometer(
            x = x,
            y = y,
            z = z,
            yaw = yaw,
            actuator = actuator
        )

        publishCommand(command)
    }

    private fun handleGyroscope(
        x: Float,
        y: Float,
        z: Float
    ) {

        if (!_state.value.sensorEnabled) return

        val now = System.nanoTime()
        val previous = previousGyroscopeTime

        previousGyroscopeTime = now

        if (previous == null) return

        val elapsedSeconds =
            ((now - previous) / 1_000_000_000.0)
                .toFloat()
                .coerceIn(0f, 0.1f)

        if (!sensorManager.accelerometerAvailable) {

            pitch = (
                    pitch + x * elapsedSeconds / 1.57f
                    ).coerceIn(-1f, 1f)

            roll = (
                    roll + z * elapsedSeconds / 1.57f
                    ).coerceIn(-1f, 1f)
        }

        yaw = (
                yaw + y * elapsedSeconds / 1.57f
                ).coerceIn(-1f, 1f)

        val command = controller.createCommand(
            pitch = pitch,
            yaw = yaw,
            roll = roll,
            actuator = actuator,
            source = MotionInputSource.GYROSCOPE
        )

        publishCommand(command)
    }

    private fun publishCommand(
        command: MotionCommand?
    ) {

        val current = _state.value

        _state.value = current.copy(
            command = command ?: current.command,
            commandsSent = controller.commandsSent,
            commandsDropped = controller.commandsDropped,
            synchronizationStatus =
                if (command != null) {
                    "Command ready"
                } else {
                    current.synchronizationStatus
                }
        )
    }

    fun resetMotion() {

        setSensorEnabled(false)

        pitch = 0f
        yaw = 0f
        roll = 0f
        actuator = 0f

        previousGyroscopeTime = null

        publishCommand(controller.reset())

        _state.value = _state.value.copy(
            synchronizationStatus = "Neutral position"
        )
    }

    override fun onCleared() {

        sensorManager.stop()

        super.onCleared()
    }
}
