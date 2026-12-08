package com.yasmin.ultimate

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.yasmin.ultimate.ui.Phase0Screen
import com.yasmin.ultimate.ui.theme.YasminTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            YasminTheme {
                Phase0Screen()
            }
        }
    }
}
