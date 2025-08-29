package com.jawaher.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.jawaher.app.navigation.NavGraph
import com.jawaher.app.ui.theme.JawaherTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            JawaherTheme {
                NavGraph()
            }
        }
    }
}
