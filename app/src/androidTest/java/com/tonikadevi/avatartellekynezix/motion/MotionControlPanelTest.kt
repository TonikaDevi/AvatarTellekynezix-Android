
/*
 * Author: Tonika Devi Avanigadda
 * Course: SE 640 - Foundations of Software Engineering
 * University: St. Cloud State University
 * Assignment: Midterm Exam
 * GitHub Ticket: #55 (UI-03)
 * Description: Automated UI tests for Avatar Motion Controls
 */

package com.tonikadevi.avatartellekynezix.motion

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.tonikadevi.avatartellekynezix.MainActivity
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MotionControlPanelTest {

    @get:Rule
    val composeTestRule =
        createAndroidComposeRule<MainActivity>()

    private fun verifyText(label: String) {
        composeTestRule
            .onNodeWithText(label)
            .performScrollTo()
            .assertIsDisplayed()
    }

    @Test
    fun motionControlHeadingIsDisplayed() {
        verifyText("Avatar Motion Controls")
    }

    @Test
    fun sensorConfigurationIsDisplayed() {
        verifyText("Sensor Configuration")
        verifyText("Accelerometer")
        verifyText("Gyroscope")
    }

    @Test
    fun motionSensorControlIsDisplayed() {
        verifyText("Enable Motion Sensors")
    }

    @Test
    fun touchscreenControlsAreDisplayed() {
        verifyText("Touchscreen Controls")
        verifyText("Pitch")
        verifyText("Yaw")
        verifyText("Roll")
    }

    @Test
    fun secondaryActuatorIsDisplayed() {
        verifyText("Secondary Actuator")
    }

    @Test
    fun resetMotionButtonIsDisplayed() {
        composeTestRule
            .onNodeWithText("Reset Motion")
            .performScrollTo()
            .assertIsDisplayed()
            .assertHasClickAction()
            .performClick()
    }

    @Test
    fun motionCommandMonitorIsDisplayed() {
        verifyText("Motion Command Monitor")
        verifyText("Input Source")
        verifyText("Sequence Number")
        verifyText("Timestamp")
    }
}
