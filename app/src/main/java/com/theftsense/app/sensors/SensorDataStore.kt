package com.theftsense.app.sensors

import androidx.compose.runtime.mutableFloatStateOf

object SensorDataStore {

    var x = mutableFloatStateOf(0f)

    var y = mutableFloatStateOf(0f)

    var z = mutableFloatStateOf(0f)
}