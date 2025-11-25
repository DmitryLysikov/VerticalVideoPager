package ru.dima.verticalvideopager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import ru.dima.verticalvideopager.ui.theme.VerticalVideoPagerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VerticalVideoPagerTheme {
                VerticalVideoPager()
            }
        }
    }
}