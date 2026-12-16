package com.theftsense.app.sensors

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorManager
import android.hardware.SensorEvent

class SensorManagerHelper(
    context: Context
) {

    private val sensorManager =
        context.getSystemService(
            Context.SENSOR_SERVICE
        ) as SensorManager

    val accelerometer: Sensor? =
        sensorManager.getDefaultSensor(
            Sensor.TYPE_ACCELEROMETER
        )

    fun isAccelerometerAvailable(): Boolean {
        return accelerometer != null
    }
    fun getAccelerationData(
        event: SensorEvent
    ): AccelerationData {

        return AccelerationData(
            x = event.values[0],
            y = event.values[1],
            z = event.values[2]
        )
    }
}