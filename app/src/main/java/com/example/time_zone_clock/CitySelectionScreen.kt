package com.example.time_zone_clock

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CitySelectionScreen(
    onShowTime: (List<String>) -> Unit
) {

    var savedCities by rememberSaveable {
        mutableStateOf(arrayListOf<String>())
    }

    val selectedCities = savedCities.toSet()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFEDE3D0))
            .safeDrawingPadding()
            .padding(16.dp)
    ) {

        Text(
            text = "Strefy czasowe",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Serif,
            color = Color(0xFF493725)
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Wybierz strefy czasowe, które chcesz zobaczyć",
            fontSize = 15.sp,
            fontFamily = FontFamily.Serif,
            color = Color(0xFF755C43)
        )

        Spacer(modifier = Modifier.height(20.dp))

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(cities) { city ->
                ChoiceButton(
                    city = city.name,
                    country = city.country,
                    selectedCities = selectedCities,
                    onSelectionChange = {
                        savedCities = ArrayList(it)
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        ActivityButton(
            onClick = {
                onShowTime(selectedCities.toList())
            }
        )
    }
}