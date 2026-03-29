package com.example.flightsearch.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.flightsearch.ui.viewmodel.FlightSearchViewModel


private val sampleDestinations = listOf(
    "LAX" to "Los Angeles International",
    "JFK" to "John F. Kennedy International",
    "ORD" to "Chicago O'Hare",
    "MIA" to "Miami International",
    "SEA" to "Seattle-Tacoma"
)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FlightScreen(
    departureCode: String,
    viewModel: FlightSearchViewModel,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Flights from $departureCode") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            Text(
                text = "Suggested destinations from $departureCode",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn {
                items(sampleDestinations) { (destCode, destName) ->
                    FlightCard(
                        departureCode = departureCode,
                        destinationCode = destCode,
                        destinationName = destName,
                        onFavoriteClick = {
                            viewModel.addFavorite(departureCode, destCode)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun FlightCard(
    departureCode: String,
    destinationCode: String,
    destinationName: String,
    onFavoriteClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = "$departureCode → $destinationCode",
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = destinationName,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            IconButton(onClick = onFavoriteClick) {
                Icon(
                    imageVector = Icons.Default.FavoriteBorder,
                    contentDescription = "Add to favorites"
                )
            }
        }
    }
}