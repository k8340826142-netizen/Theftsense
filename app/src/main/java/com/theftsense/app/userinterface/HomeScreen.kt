#!/usr/bin/env kotlin
package com.theftsense.app.userinterface

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.theftsense.app.alarm.AlarmController
import com.theftsense.app.sensors.SensorManagerHelper
import android.content.Intent
import com.theftsense.app.service.SensorMonitoringService
import com.theftsense.app.sensors.SensorDataStore
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.TextButton
import android.content.Context.MODE_PRIVATE



@Composable
fun HomeScreen() {

    var protectionEnabled by remember {
        mutableStateOf(false)
    }
    var showPinDialog by remember {
        mutableStateOf(false)
    }

    var enteredPin by remember {
        mutableStateOf("")
    }
    var showSettingsDialog by remember {
        mutableStateOf(false)
    }

    var newPin by remember {
        mutableStateOf("")
    }
    val xValue = SensorDataStore.x.floatValue
    val yValue = SensorDataStore.y.floatValue
    val zValue = SensorDataStore.z.floatValue
    val magnitude =
        kotlin.math.sqrt(
            xValue * xValue +
                    yValue * yValue +
                    zValue * zValue
        )

    val context = LocalContext.current
    val sharedPreferences =
        context.getSharedPreferences(
            "TheftSensePrefs",
            MODE_PRIVATE
        )
    var savedPin by remember {
        mutableStateOf(
            sharedPreferences.getString(
                "pin",
                "1234"
            ) ?: "1234"
        )
    }
    val alarmController = AlarmController()

    LaunchedEffect(magnitude, protectionEnabled) {

        if (
            protectionEnabled &&
            magnitude > 9.5f
        ) {
            alarmController.triggerAlarm(context)
        }
    }

    val sensorHelper = SensorManagerHelper(context)

    val accelerometerAvailable =
        sensorHelper.isAccelerometerAvailable()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),

        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "🛡 TheftSense",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text =
                if (protectionEnabled)
                    "Protection Active"
                else
                    "Protection Disabled"
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text =
                if (accelerometerAvailable)
                    "✅ Accelerometer Available"
                else
                    "❌ Accelerometer Not Available"
        )
        Spacer(modifier = Modifier.height(8.dp))

        Text(text = "X: $xValue")

        Text(text = "Y: $yValue")

        Text(text = "Z: $zValue")

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Magnitude: $magnitude"
        )
        Text(
            text =
                if (protectionEnabled &&
                    magnitude > 9.5f)
                    "🚨 Suspicious Movement"
                else
                    "✅ Normal Movement"
        )


        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {

                if (!protectionEnabled) {

                    protectionEnabled = true
                    alarmController.stopAlarm()

                    context.startService(
                        Intent(
                            context,
                            SensorMonitoringService::class.java
                        )
                    )

                } else {

                    showPinDialog = true
                }
            }
        ) {
            Text(
                if (protectionEnabled)
                    "Disable Protection"
                else
                    "Enable Protection"
            )
        }
        if (showPinDialog) {

        AlertDialog(
            onDismissRequest = {
                showPinDialog = false
            },
            title = {
                Text("Enter PIN")
            },
            text = {

                OutlinedTextField(
                    value = enteredPin,
                    onValueChange = {
                        enteredPin = it
                    },
                    label = {
                        Text("PIN")
                    }
                )
            },
            confirmButton = {

                TextButton(
                    onClick = {

                        if (enteredPin == savedPin) {

                            alarmController.stopAlarm()

                            protectionEnabled = false

                            context.stopService(
                                Intent(
                                    context,
                                    SensorMonitoringService::class.java
                                )
                            )

                            enteredPin = ""

                            showPinDialog = false
                        }
                    }
                ) {
                    Text("Unlock")
                }
            },
            dismissButton = {

                TextButton(
                    onClick = {
                        showPinDialog = false
                    }
                ) {
                    Text("Cancel")
                }
            }
        )
    }
        if (showSettingsDialog) {

            AlertDialog(
                onDismissRequest = {
                    showSettingsDialog = false
                },
                title = {
                    Text("Change PIN")
                },
                text = {

                    OutlinedTextField(
                        value = newPin,
                        onValueChange = {
                            newPin = it
                        },
                        label = {
                            Text("New PIN")
                        }
                    )
                },
                confirmButton = {

                    TextButton(
                        onClick = {

                            if (newPin.isNotEmpty()) {

                                savedPin = newPin

                                sharedPreferences.edit()
                                    .putString("pin", newPin)
                                    .apply()

                                newPin = ""

                                showSettingsDialog = false
                            }
                        }
                    ) {
                        Text("Save")
                    }
                },
                dismissButton = {

                    TextButton(
                        onClick = {
                            showSettingsDialog = false
                        }
                    ) {
                        Text("Cancel")
                    }
                }
            )
        }


        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                alarmController.triggerAlarm(context)
            }
        ) {
            Text("Test Alarm")
        }
        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                showSettingsDialog = true
            }
        ) {
            Text("⚙ Settings")
        }
    }
}

