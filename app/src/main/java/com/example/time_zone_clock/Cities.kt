package com.example.time_zone_clock

data class City(
    val name: String,
    val country: String,
    val zoneId: String
)

val cities = listOf(
    City("Warsaw", "Poland", "Europe/Warsaw"),
    City("London", "United Kingdom", "Europe/London"),
    City("New York", "United States", "America/New_York"),
    City("Los Angeles", "United States", "America/Los_Angeles"),
    City("Lisbon", "Portugal", "Europe/Lisbon"),
    City("Sydney", "Australia", "Australia/Sydney"),
    City("Tokyo", "Japan", "Asia/Tokyo"),
    City("Dubai", "United Arab Emirates", "Asia/Dubai")
)