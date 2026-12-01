package com.example.time_zone_clock

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.time_zone_clock.ui.theme.TimezoneclockTheme

class TimeActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val selectedCities =
            intent.getStringArrayListExtra("selected_cities")
                ?: arrayListOf()

        enableEdgeToEdge()

        setContent {
            TimezoneclockTheme {
                TimeScreen(selectedCities)
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("CYKL_ZYCIA", "TimeActivity: onDestroy()")
    }
}