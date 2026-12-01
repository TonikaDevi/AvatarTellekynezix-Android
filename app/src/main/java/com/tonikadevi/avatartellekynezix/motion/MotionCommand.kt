
/*
 * Author: Tonika Devi Avanigadda
 * Course: SE 640 - Foundations of Software Engineering
 * University: St. Cloud State University
 * Assignment: Midterm Exam
 * GitHub Ticket: #55 (UI-03)
 * Description: Multimodal Input and Avatar Motion Synchronization
 */

package com.tonikadevi.avatartellekynezix.motion

enum class MotionInputSource {
    TOUCHSCREEN,
    ACCELEROMETER,
    GYROSCOPE,
    RESET
}

data class MotionCommand(
    val pitch: Float = 0f,
    val yaw: Float = 0f,
    val roll: Float = 0f,
    val actuator: Float = 0f,
    val source: MotionInputSource = MotionInputSource.RESET,
    val timestamp: Long = System.currentTimeMillis(),
    val sequenceNumber: Long = 0L
)

data class MotionState(
    val command: MotionCommand = MotionCommand(),
    val accelerometerAvailable: Boolean = false,
    val gyroscopeAvailable: Boolean = false,
    val sensorEnabled: Boolean = false,
    val commandsSent: Long = 0L,
    val commandsDropped: Long = 0L,
    val synchronizationStatus: String = "Ready"
)
