package com.example.mvvm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.mvvm.ui.screens.LecturaScreen
import com.example.mvvm.ui.theme.MvvmTheme

// Práctica 2: Ajustes de lectura con vista previa en vivo (app "LeeMás")
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MvvmTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LecturaScreen(
                        onBack = { finish() }, // solo hay una pantalla: la flecha cierra la app
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
