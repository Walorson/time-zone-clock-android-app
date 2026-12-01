package com.example.time_zone_clock

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.time_zone_clock.ui.theme.TimezoneclockTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            TimezoneclockTheme {

                CitySelectionScreen(
                    onShowTime = { selectedCities ->

                        val intent = Intent(
                            this@MainActivity,
                            TimeActivity::class.java
                        )

                        intent.putStringArrayListExtra(
                            "selected_cities",
                            ArrayList(selectedCities)
                        )

                        startActivity(intent)
                    }
                )
            }
        }
    }
}