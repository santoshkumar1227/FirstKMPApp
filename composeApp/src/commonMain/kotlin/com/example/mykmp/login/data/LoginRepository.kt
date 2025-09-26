package com.example.mykmp.login.data

import com.example.mykmp.data.UserPreferences

class LoginRepository(private val prefs: UserPreferences) {

    suspend fun saveLogin(username: String, password: String) {
        prefs.saveUsername(username)
        prefs.savePassword(password)
    }

    suspend fun getLogin(): Pair<String?, String?> {
        return prefs.getUsername() to prefs.getPassword()
    }
}