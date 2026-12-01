package com.example.time_zone_clock

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.time_zone_clock.ui.theme.TimezoneclockTheme
import java.time.ZonedDateTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.delay

class TimeActivity : ComponentActivity() {
    override fun onDestroy() {
        super.onDestroy()
        Log.d("CYKL_ZYCIA", "TimeActivity: onDestroy()")
    }

    val cityTimeZones = mapOf(
        "Warsaw" to ("Poland" to "Europe/Warsaw"),
        "London" to ("United Kingdom" to "Europe/London"),
        "New York" to ("United States" to "America/New_York"),
        "Los Angeles" to ("United States" to "America/Los_Angeles"),
        "Lisbon" to ("Portugal" to "Europe/Lisbon"),
        "Sydney" to ("Australia" to "Australia/Sydney"),
        "Tokyo" to ("Japan" to "Asia/Tokyo"),
        "Dubai" to ("United Arab Emirates" to "Asia/Dubai")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val selectedCities =
            intent.getStringArrayListExtra("selected_cities")
                ?: arrayListOf()

        enableEdgeToEdge()
        setContent {

            var currentDateTime by rememberSaveable {
                mutableStateOf(
                    ZonedDateTime.now(ZoneId.systemDefault())
                )
            }

            LaunchedEffect(Unit) {
                this@TimeActivity.lifecycle.repeatOnLifecycle(
                    Lifecycle.State.RESUMED
                ) {
                    while (true) {
                        currentDateTime = ZonedDateTime.now(
                            ZoneId.systemDefault()
                        )

                        delay(1000L)
                    }
                }
            }

            val currentTime = currentDateTime.format(
                DateTimeFormatter.ofPattern("HH:mm:ss")
            )

            val currentDate = currentDateTime.format(
                DateTimeFormatter.ofPattern(
                    "EEEE, d MMMM yyyy",
                    Locale("pl", "PL")
                )
            )

            TimezoneclockTheme {

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0xFFEDE3D0))
                        .safeDrawingPadding()
                        .padding(16.dp)
                ) {

                    // CZAS LOKALNY
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        Text(
                            text = "Czas lokalny",
                            fontSize = 18.sp,
                            fontFamily = FontFamily.Serif,
                            color = Color(0xFF755C43)
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = currentTime,
                            fontSize = 48.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.Serif,
                            color = Color(0xFF493725)
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = currentDate,
                            fontSize = 15.sp,
                            fontFamily = FontFamily.Serif,
                            color = Color(0xFF755C43)
                        )
                    }

                    // SEPARATOR
                    HorizontalDivider(
                        thickness = 1.dp,
                        color = Color(0xFFB7A58B)
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    // TYTUŁ LISTY
                    Text(
                        text = "Wybrane miasta",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Serif,
                        color = Color(0xFF493725)
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    // LISTA MIAST
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(items = selectedCities) { city ->

                            val cityInfo = cityTimeZones[city]

                            val country = cityInfo?.first ?: "Nieznany kraj"
                            val zoneId = cityInfo?.second?.let { zone ->
                                ZoneId.of(zone)
                            } ?: ZoneId.systemDefault()

                            val cityTime = currentDateTime.withZoneSameInstant(zoneId)

                            val formattedTime = cityTime.format(
                                DateTimeFormatter.ofPattern("HH:mm:ss")
                            )

                            val localOffset = ZoneId.systemDefault()
                                .rules
                                .getOffset(cityTime.toInstant())

                            val cityOffset = cityTime.offset

                            val difference = (cityOffset.totalSeconds - localOffset.totalSeconds) / 3600

                            val currentOffset = when {
                                difference > 0 -> "+${difference}h"
                                difference < 0 -> "${difference}h"
                                else -> "0h"
                            }

                            TimeZoneButton(
                                city = city,
                                country = country,
                                time = formattedTime,
                                offset = currentOffset
                            )
                        }
                    }
                }
            }
        }
    }
}