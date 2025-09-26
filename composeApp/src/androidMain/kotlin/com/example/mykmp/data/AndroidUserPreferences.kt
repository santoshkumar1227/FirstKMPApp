package com.example.mykmp.data

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first

private val Context.dataStore by preferencesDataStore("user_prefs")

class AndroidUserPreferences(private val context: Context) : UserPreferences {

    private val USERNAME = stringPreferencesKey("username")
    private val PASSWORD = stringPreferencesKey("password")

    override suspend fun saveUsername(username: String) {
        context.dataStore.edit { it[USERNAME] = username }
    }

    override suspend fun getUsername(): String? {
        return context.dataStore.data.first()[USERNAME]
    }

    override suspend fun savePassword(password: String) {
        context.dataStore.edit { it[PASSWORD] = password }
    }

    override suspend fun getPassword(): String? {
        return context.dataStore.data.first()[PASSWORD]
    }
}
