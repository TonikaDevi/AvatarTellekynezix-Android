
/*
 * Author: Tonika Devi Avanigadda
 * Course: SE 640 - Foundations of Software Engineering
 * University: St. Cloud State University
 * Assignment: Midterm Exam
 * GitHub Ticket: #55 (UI-03)
 * Description: Automated unit tests for motion control
 */

package com.tonikadevi.avatartellekynezix.motion

import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class MotionControllerTest {

    private var currentTime = 1000L
    private var timestamp = 1700000000000L

    private lateinit var controller: MotionController

    @Before
    fun setup() {
        currentTime = 1000L
        timestamp = 1700000000000L

        controller = MotionController(
            minimumIntervalMs = 100L,
            monotonicClock = { currentTime },
            timestampClock = { timestamp }
        )
    }

    @Test
    fun normalizationReturnsCorrectValue() {
        assertEquals(
            0.5f,
            controller.normalize(5f, 10f),
            0.001f
        )
    }

    @Test
    fun normalizationClampsUpperBoundary() {
        assertEquals(
            1f,
            controller.normalize(20f, 10f),
            0.001f
        )
    }

    @Test
    fun normalizationClampsLowerBoundary() {
        assertEquals(
            -1f,
            controller.normalize(-20f, 10f),
            0.001f
        )
    }

    @Test
    fun normalizationHandlesInvalidValues() {
        assertEquals(
            0f,
            controller.normalize(5f, 0f),
            0.001f
        )

        assertEquals(
            0f,
            controller.normalize(Float.NaN, 10f),
            0.001f
        )

        assertEquals(
            0f,
            controller.normalize(
                Float.POSITIVE_INFINITY,
                10f
            ),
            0.001f
        )
    }

    @Test
    fun touchscreenCommandIsGeneratedCorrectly() {

        val command = requireNotNull(
            controller.fromTouch(
                pitch = 0.5f,
                yaw = -0.4f,
                roll = 0.3f,
                actuator = 0.7f
            )
        )

        assertEquals(
            MotionInputSource.TOUCHSCREEN,
            command.source
        )

        assertEquals(0.5f, command.pitch, 0.001f)
        assertEquals(-0.4f, command.yaw, 0.001f)
        assertEquals(0.3f, command.roll, 0.001f)
        assertEquals(0.7f, command.actuator, 0.001f)
    }

    @Test
    fun accelerometerCommandIsGeneratedCorrectly() {

        val command = requireNotNull(
            controller.fromAccelerometer(
                x = 4.905f,
                y = 9.81f,
                z = 0f,
                yaw = 0.2f,
                actuator = 0.4f
            )
        )

        assertEquals(
            MotionInputSource.ACCELEROMETER,
            command.source
        )

        assertEquals(1f, command.pitch, 0.001f)
        assertEquals(0.2f, command.yaw, 0.001f)
        assertEquals(0.5f, command.roll, 0.001f)
        assertEquals(0.4f, command.actuator, 0.001f)
    }

    @Test
    fun gyroscopeCommandIsGeneratedCorrectly() {

        val command = requireNotNull(
            controller.fromGyroscope(
                x = 1.57f,
                y = -3.14f,
                z = 0f,
                actuator = 0.3f
            )
        )

        assertEquals(
            MotionInputSource.GYROSCOPE,
            command.source
        )

        assertEquals(0.5f, command.pitch, 0.001f)
        assertEquals(-1f, command.yaw, 0.001f)
        assertEquals(0f, command.roll, 0.001f)
        assertEquals(0.3f, command.actuator, 0.001f)
    }

    @Test
    fun commandContainsCorrectTimestamp() {

        val command = requireNotNull(
            controller.fromTouch(
                0f, 0f, 0f, 0f
            )
        )

        assertEquals(timestamp, command.timestamp)
    }

    @Test
    fun commandSequenceNumberIncreases() {

        val first = requireNotNull(
            controller.fromTouch(
                0f, 0f, 0f, 0f
            )
        )

        currentTime += 100L

        val second = requireNotNull(
            controller.fromTouch(
                0.5f, 0f, 0f, 0f
            )
        )

        assertEquals(1L, first.sequenceNumber)
        assertEquals(2L, second.sequenceNumber)
        assertEquals(2L, controller.commandsSent)
    }

    @Test
    fun rateLimiterRejectsRapidCommands() {

        val first = controller.fromTouch(
            0f, 0f, 0f, 0f
        )

        currentTime += 50L

        val second = controller.fromTouch(
            0.5f, 0f, 0f, 0f
        )

        assertNotNull(first)
        assertNull(second)

        assertEquals(1L, controller.commandsSent)
        assertEquals(1L, controller.commandsDropped)
    }

    @Test
    fun rateLimiterAcceptsCommandAfterInterval() {

        controller.fromTouch(
            0f, 0f, 0f, 0f
        )

        currentTime += 100L

        val command = controller.fromTouch(
            0.5f, 0.5f, 0f, 0f
        )

        assertNotNull(command)
        assertEquals(2L, controller.commandsSent)
        assertEquals(0L, controller.commandsDropped)
    }

    @Test
    fun resetReturnsAvatarToNeutralPosition() {

        controller.fromTouch(
            0.8f, -0.5f, 0.4f, 0.7f
        )

        val resetCommand = controller.reset()

        assertEquals(
            MotionInputSource.RESET,
            resetCommand.source
        )

        assertEquals(0f, resetCommand.pitch, 0.001f)
        assertEquals(0f, resetCommand.yaw, 0.001f)
        assertEquals(0f, resetCommand.roll, 0.001f)
        assertEquals(0f, resetCommand.actuator, 0.001f)

        assertEquals(2L, resetCommand.sequenceNumber)
        assertEquals(2L, controller.commandsSent)
        assertEquals(0L, controller.commandsDropped)
    }
}
