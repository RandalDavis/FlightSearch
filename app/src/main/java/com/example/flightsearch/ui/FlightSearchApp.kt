package com.example.flightsearch.ui

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.flightsearch.data.FlightSearchDatabase
import com.example.flightsearch.data.FlightSearchRepository
import com.example.flightsearch.data.datastore.UserPreferencesRepository
import com.example.flightsearch.ui.screens.FlightScreen
import com.example.flightsearch.ui.screens.SearchScreen
import com.example.flightsearch.ui.viewmodel.FlightSearchViewModel

@Composable
fun FlightSearchApp() {
    val navController = rememberNavController()

    // Create dependencies (simple student style)
    val database = FlightSearchDatabase.getDatabase(navController.context)
    val repository = FlightSearchRepository(
        airportDao = database.airportDao(),
        favoriteDao = database.favoriteDao()
    )
    val preferencesRepository = UserPreferencesRepository(navController.context)

    val viewModel: FlightSearchViewModel = viewModel {
        FlightSearchViewModel(repository, preferencesRepository)
    }

    NavHost(navController = navController, startDestination = "search") {
        composable("search") {
            SearchScreen(
                viewModel = viewModel,
                onAirportSelected = { code ->
                    navController.navigate("flights/$code")
                }
            )
        }
        composable("flights/{departureCode}") { backStackEntry ->
            val departureCode = backStackEntry.arguments?.getString("departureCode") ?: ""
            FlightScreen(
                departureCode = departureCode,
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}