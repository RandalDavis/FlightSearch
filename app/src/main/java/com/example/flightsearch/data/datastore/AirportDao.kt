package com.example.flightsearch.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface AirportDao {
    @Query("SELECT * FROM airport ORDER BY iataCode ASC")
    fun getAllAirports(): Flow<List<Airport>>

    @Query("""
        SELECT * FROM airport 
        WHERE iataCode LIKE '%' || :query || '%' 
        OR name LIKE '%' || :query || '%' 
        ORDER BY iataCode ASC
    """)
    fun searchAirports(query: String): Flow<List<Airport>>

    @Insert
    suspend fun insertAll(airports: List<Airport>)
}