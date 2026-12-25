package com.trinityitsol.goaldigger

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.trinityitsol.goaldigger.feature.dashboard.DashboardScreen
import com.trinityitsol.goaldigger.ui.theme.GoalDiggerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            GoalDiggerTheme {
                DashboardScreen()
            }
        }
    }
}
