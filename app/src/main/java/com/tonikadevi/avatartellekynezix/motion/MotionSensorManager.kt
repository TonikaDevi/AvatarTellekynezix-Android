
/*
 * Author: Tonika Devi Avanigadda
 * Course: SE 640 - Foundations of Software Engineering
 * University: St. Cloud State University
 * Assignment: Midterm Exam
 * GitHub Ticket: #55 (UI-03)
 * Description: Android motion sensor management
 */

package com.tonikadevi.avatartellekynezix.motion

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager

class MotionSensorManager(
    context: Context,
    private val onAccelerometer: (Float, Float, Float) -> Unit,
    private val onGyroscope: (Float, Float, Float) -> Unit
) : SensorEventListener {

    private val sensorManager =
        context.getSystemService(Context.SENSOR_SERVICE)
                as SensorManager

    private val accelerometer =
        sensorManager.getDefaultSensor(
            Sensor.TYPE_ACCELEROMETER
        )

    private val gyroscope =
        sensorManager.getDefaultSensor(
            Sensor.TYPE_GYROSCOPE
        )

    val accelerometerAvailable: Boolean
        get() = accelerometer != null

    val gyroscopeAvailable: Boolean
        get() = gyroscope != null

    var isRunning: Boolean = false
        private set

    fun start(): Boolean {

        if (isRunning) return true

        var accelerometerRegistered = false
        var gyroscopeRegistered = false

        accelerometer?.let { sensor ->

            accelerometerRegistered =
                sensorManager.registerListener(
                    this,
                    sensor,
                    SensorManager.SENSOR_DELAY_GAME
                )
        }

        gyroscope?.let { sensor ->

            gyroscopeRegistered =
                sensorManager.registerListener(
                    this,
                    sensor,
                    SensorManager.SENSOR_DELAY_GAME
                )
        }

        isRunning =
            accelerometerRegistered || gyroscopeRegistered

        return isRunning
    }

    fun stop() {

        sensorManager.unregisterListener(this)

        isRunning = false
    }

    override fun onSensorChanged(event: SensorEvent?) {

        if (!isRunning || event == null) return

        if (event.values.size < 3) return

        val x = event.values[0]
        val y = event.values[1]
        val z = event.values[2]

        if (!x.isFinite() ||
            !y.isFinite() ||
            !z.isFinite()
        ) return

        when (event.sensor.type) {

            Sensor.TYPE_ACCELEROMETER -> {

                onAccelerometer(x, y, z)
            }

            Sensor.TYPE_GYROSCOPE -> {

                onGyroscope(x, y, z)
            }
        }
    }

    override fun onAccuracyChanged(
        sensor: Sensor?,
        accuracy: Int
    ) {
        // No action required for this implementation.
    }
}
