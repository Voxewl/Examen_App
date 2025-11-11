package com.example.examen_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import com.example.examen_app.auth.LoginScreen
import com.example.examen_app.components.AuthNavGraph
import com.example.examen_app.ui.theme.Examen_AppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Examen_AppTheme {
                AuthNavGraph()
            }
        }
    }
}
