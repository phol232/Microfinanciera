package com.example.microfinanciera

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.microfinanciera.navigation.AppNavHost
import com.example.microfinanciera.theme.MicrofinTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MicrofinTheme {
                AppNavHost()
            }
        }
    }
}
