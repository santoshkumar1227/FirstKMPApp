package com.example.mykmp.data

interface UserPreferences {
    suspend fun saveUsername(username: String)
    suspend fun getUsername(): String?
    suspend fun savePassword(password: String)
    suspend fun getPassword(): String?
}