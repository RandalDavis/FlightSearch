package com.example.flightsearch.data.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_preferences")

class UserPreferencesRepository(private val context: Context) {

    private val LAST_SEARCH_QUERY = stringPreferencesKey("last_search_query")

    val lastSearchQuery: Flow<String> = context.dataStore.data
        .map { preferences ->
            preferences[LAST_SEARCH_QUERY] ?: ""
        }

    suspend fun saveLastSearchQuery(query: String) {
        context.dataStore.edit { preferences ->
            preferences[LAST_SEARCH_QUERY] = query
        }
    }
}