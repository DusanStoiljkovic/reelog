package com.dusanstoiljkovic.reelog.core.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.dusanstoiljkovic.reelog.core.domain.SettingsRepository
import com.dusanstoiljkovic.reelog.core.domain.ThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class DefaultSettingsRepository(
    private val dataStore: DataStore<Preferences>,
) : SettingsRepository {

    private val themeKey = stringPreferencesKey("theme_mode")

    override val themeMode: Flow<ThemeMode> = dataStore.data.map { prefs ->
        // Stored as the enum's name; anything unknown falls back to SYSTEM.
        prefs[themeKey]
            ?.let { saved -> ThemeMode.entries.find { it.name == saved } }
            ?: ThemeMode.SYSTEM
    }

    override suspend fun setThemeMode(mode: ThemeMode) {
        dataStore.edit { prefs -> prefs[themeKey] = mode.name }
    }
}
