package com.theftsense.app.detector

import kotlin.math.sqrt

class TheftDetectionEngine {

    fun isSuspicious(
        x: Float,
        y: Float,
        z: Float
    ): Boolean {

        val magnitude =
            sqrt(
                x * x +
                        y * y +
                        z * z
            )

        return magnitude > 20f
    }
}