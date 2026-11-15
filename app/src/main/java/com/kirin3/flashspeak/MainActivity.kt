package com.kirin3.flashspeak

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.kirin3.design.theme.FlashSpeakTheme
import com.kirin3.flashspeak.navigation.EntranceNavigation

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FlashSpeakTheme {
                EntranceNavigation()
            }
        }
    }
}
