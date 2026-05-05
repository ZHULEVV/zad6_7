package com.example.zad6_7

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.zad6_7.ui.BleScannerScreen
import com.example.zad6_7.ui.theme.Zad6_7Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Zad6_7Theme {
                BleScannerScreen()
            }
        }
    }
}
