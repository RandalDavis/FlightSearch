package com.example.flightsearch.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first

class FlightSearchRepository(
    private val airportDao: AirportDao,
    private val favoriteDao: FavoriteDao
) {
    val allFavorites: Flow<List<Favorite>> = favoriteDao.getAllFavorites()

    fun searchAirports(query: String): Flow<List<Airport>> = airportDao.searchAirports(query)

    suspend fun addFavorite(departure: String, destination: String) {
        favoriteDao.insert(Favorite(departureCode = departure, destinationCode = destination))
    }

    suspend fun removeFavorite(favorite: Favorite) {
        favoriteDao.delete(favorite)
    }

    suspend fun populateDatabaseIfEmpty() {
        if (airportDao.getAllAirports().first().isEmpty()) {
            val sampleAirports = listOf(
                Airport(iataCode = "PHX", name = "Phoenix Sky Harbor International"),
                Airport(iataCode = "LAX", name = "Los Angeles International"),
                Airport(iataCode = "JFK", name = "John F. Kennedy International"),
                Airport(iataCode = "ORD", name = "Chicago O'Hare International"),
                Airport(iataCode = "MIA", name = "Miami International"),
                Airport(iataCode = "SEA", name = "Seattle-Tacoma International")
            )
            airportDao.insertAll(sampleAirports)
        }
    }
}