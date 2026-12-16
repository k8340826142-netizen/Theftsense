package com.theftsense.app.service

import android.app.Service
import android.content.Intent
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.IBinder
import com.theftsense.app.detector.TheftDetectionEngine
import com.theftsense.app.alarm.AlarmController
import com.theftsense.app.sensors.SensorDataStore


class SensorMonitoringService :
    Service(),
    SensorEventListener {

    private lateinit var sensorManager: SensorManager
    private val theftDetectionEngine =
        TheftDetectionEngine()
    private val alarmController =
        AlarmController()

    override fun onCreate() {
        super.onCreate()

        sensorManager =
            getSystemService(
                SENSOR_SERVICE
            ) as SensorManager

        val accelerometer =
            sensorManager.getDefaultSensor(
                Sensor.TYPE_ACCELEROMETER
            )

        accelerometer?.let {
            sensorManager.registerListener(
                this,
                it,
                SensorManager.SENSOR_DELAY_NORMAL
            )
        }
    }

    override fun onSensorChanged(
        event: SensorEvent?
    ) {

        if (event == null) return

        val x = event.values[0]
        val y = event.values[1]
        val z = event.values[2]

        println("ACCEL: $x $y $z")

        SensorDataStore.x.floatValue = x
        SensorDataStore.y.floatValue = y
        SensorDataStore.z.floatValue = z

        val suspicious =
            theftDetectionEngine.isSuspicious(
                x,
                y,
                z
            )

        if (suspicious) {

            println("🚨 Suspicious Movement Detected")

            alarmController.triggerAlarm(this)

        }
    }

    override fun onAccuracyChanged(
        sensor: Sensor?,
        accuracy: Int
    ) {

    }

    override fun onBind(
        intent: Intent?
    ): IBinder? {
        return null
    }
}