package com.esm.academyapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.esm.academyapplication.ui.theme.AcademyApplicationTheme
import com.esm.feature_home.HomeScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AcademyApplicationTheme {
                HomeScreen()
            }
        }
    }}


