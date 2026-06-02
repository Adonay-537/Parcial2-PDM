package com.example.com.pdm0126.parcial2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation3.ui.NavDisplay
import com.example.com.pdm0126.parcial2.navigation.RankeUCA_App
import com.example.com.pdm0126.parcial2.ui.theme.Parcial2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Parcial2Theme {
                RankeUCA_App()
            }
        }
    }
}

