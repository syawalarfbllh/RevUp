package com.example.revup.ui

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// Membuat DataStore instance
private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class ThemeManager(context: Context) {

    private val dataStore = context.dataStore

    companion object {
        val IS_DARK_MODE = booleanPreferencesKey("is_dark_mode")
    }

    // Flow untuk mendapatkan status dark mode secara real-time
    val isDarkMode: Flow<Boolean> = dataStore.data.map {
        it[IS_DARK_MODE] ?: false
    }

    // Fungsi untuk mengubah status dark mode
    suspend fun setDarkMode(isDark: Boolean) {
        dataStore.edit {
            it[IS_DARK_MODE] = isDark
        }
    }
}