package com.example.mykmp.splash.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.mykmp.data.UserPreferences
import com.example.mykmp.viewmodel.Screen
import com.example.mykmp.viewmodel.SharedViewModel
import kotlinx.coroutines.launch

class SplashViewModel(private val userPreferences: UserPreferences) : SharedViewModel() {
    var nextScreen by mutableStateOf<Screen>(Screen.Default)
        private set

    fun checkLogin() {
        viewModelScope.launch {
            val username = userPreferences.getUsername()
            nextScreen =
                if (username.isNullOrEmpty()) {
                    Screen.Login
                } else {
                    Screen.Home(userPreferences.getUsername() ?: "")
                }
        }
    }
}