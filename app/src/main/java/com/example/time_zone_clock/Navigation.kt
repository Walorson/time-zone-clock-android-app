package com.example.time_zone_clock

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import kotlinx.serialization.Serializable

@Serializable
data object CitySelectionRoute : NavKey

@Serializable
data class TimeRoute(
    val selectedCities: List<String>
) : NavKey

@Composable
fun AppNavigation() {

    val backStack = rememberNavBackStack(
        CitySelectionRoute
    )

    NavDisplay(
        backStack = backStack,

        onBack = {
            backStack.removeLastOrNull()
        },

        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator()
        ),

        entryProvider = entryProvider {

            entry<CitySelectionRoute> {

                CitySelectionScreen(
                    onShowTime = { selectedCities ->

                        backStack.add(
                            TimeRoute(selectedCities)
                        )
                    }
                )
            }

            entry<TimeRoute> { route ->

                TimeScreen(
                    selectedCities = route.selectedCities
                )
            }
        }
    )
}