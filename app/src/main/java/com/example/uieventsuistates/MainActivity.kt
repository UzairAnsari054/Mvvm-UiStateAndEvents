package com.example.uieventsuistates

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.uieventsuistates.myApp.AuthScreen
import com.example.uieventsuistates.ui.theme.UiEventsUiStatesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UiEventsUiStatesTheme {
                AuthScreen()
            }
        }
    }
}