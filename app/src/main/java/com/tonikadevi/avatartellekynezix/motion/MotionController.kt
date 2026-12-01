
/*
 * Author: Tonika Devi Avanigadda
 * Course: SE 640 - Foundations of Software Engineering
 * University: St. Cloud State University
 * Assignment: Midterm Exam
 * GitHub Ticket: #55 (UI-03)
 * Description: Motion normalization and command rate limiting
 */

package com.tonikadevi.avatartellekynezix.motion

class MotionController(
    private val minimumIntervalMs: Long = 100L,
    private val monotonicClock: () -> Long = {
        System.nanoTime() / 1_000_000L
    },
    private val timestampClock: () -> Long = {
        System.currentTimeMillis()
    }
) {

    private var lastCommandTime: Long? = null
    private var sequenceNumber = 0L

    var commandsSent = 0L
        private set

    var commandsDropped = 0L
        private set

    fun normalize(value: Float, maximum: Float): Float {
        if (!value.isFinite() ||
            !maximum.isFinite() ||
            maximum <= 0f
        ) {
            return 0f
        }

        return (value / maximum).coerceIn(-1f, 1f)
    }

    @Synchronized
    fun createCommand(
        pitch: Float,
        yaw: Float,
        roll: Float,
        actuator: Float,
        source: MotionInputSource,
        force: Boolean = false
    ): MotionCommand? {

        val currentTime = monotonicClock()
        val previousTime = lastCommandTime

        if (!force &&
            previousTime != null &&
            currentTime - previousTime < minimumIntervalMs
        ) {
            commandsDropped++
            return null
        }

        lastCommandTime = currentTime
        sequenceNumber++
        commandsSent++

        return MotionCommand(
            pitch = normalize(pitch, 1f),
            yaw = normalize(yaw, 1f),
            roll = normalize(roll, 1f),
            actuator = normalize(actuator, 1f),
            source = source,
            timestamp = timestampClock(),
            sequenceNumber = sequenceNumber
        )
    }

    fun fromTouch(
        pitch: Float,
        yaw: Float,
        roll: Float,
        actuator: Float
    ): MotionCommand? {

        return createCommand(
            pitch = pitch,
            yaw = yaw,
            roll = roll,
            actuator = actuator,
            source = MotionInputSource.TOUCHSCREEN
        )
    }

    fun fromAccelerometer(
        x: Float,
        y: Float,
        z: Float,
        yaw: Float,
        actuator: Float
    ): MotionCommand? {

        return createCommand(
            pitch = normalize(y, 9.81f),
            yaw = yaw,
            roll = normalize(x, 9.81f),
            actuator = actuator,
            source = MotionInputSource.ACCELEROMETER
        )
    }

    fun fromGyroscope(
        x: Float,
        y: Float,
        z: Float,
        actuator: Float
    ): MotionCommand? {

        return createCommand(
            pitch = normalize(x, 3.14f),
            yaw = normalize(y, 3.14f),
            roll = normalize(z, 3.14f),
            actuator = actuator,
            source = MotionInputSource.GYROSCOPE
        )
    }

    fun reset(): MotionCommand {

        return requireNotNull(
            createCommand(
                pitch = 0f,
                yaw = 0f,
                roll = 0f,
                actuator = 0f,
                source = MotionInputSource.RESET,
                force = true
            )
        )
    }
}
