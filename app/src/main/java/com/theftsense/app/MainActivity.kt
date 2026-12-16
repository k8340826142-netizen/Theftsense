package com.theftsense.app

import android.os.Bundle
import androidx.fragment.app.FragmentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.theftsense.app.ui.theme.TheftSenseTheme
import com.theftsense.app.userinterface.HomeScreen

class MainActivity : FragmentActivity(){

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            TheftSenseTheme {
                 HomeScreen()
            }
        }
    }
}

@Composable
fun TheftSenseHome() {

    var protectionEnabled by remember {
        mutableStateOf(false)
    }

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

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                protectionEnabled =
                    !protectionEnabled
            }
        ) {

            Text(
                if (protectionEnabled)
                    "Disable Protection"
                else
                    "Enable Protection"
            )
        }
    }
}