package com.example.mykmp.login.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.mykmp.login.data.LoginRepository
import com.example.mykmp.viewmodel.SharedViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class LoginViewModel(
    private val loginRepository: LoginRepository
) : SharedViewModel() {

    var username by mutableStateOf("")
        private set

    var password by mutableStateOf("")
        private set

    var usernameError by mutableStateOf<String?>(null)
        private set

    var passwordError by mutableStateOf<String?>(null)
        private set

    var isLoginSuccessful by mutableStateOf(false)
        private set

    var isLoading by mutableStateOf(false)
        private set

    fun onUsernameChange(newValue: String) {
        username = newValue
        usernameError = null
    }

    fun onPasswordChange(newValue: String) {
        password = newValue
        passwordError = null
    }

    fun login() {
        var valid = true

        if (username.isBlank()) {
            usernameError = "Username cannot be empty"
            valid = false
        } else if (!username.contains("@") && username.length < 10) {
            // assume email must have @, phone must be at least 10 digits
            usernameError = "Enter valid email or phone number"
            valid = false
        }

        if (password.isBlank()) {
            passwordError = "Password cannot be empty"
            valid = false
        } else if (password.length < 6) {
            passwordError = "Password must be at least 6 characters"
            valid = false
        }

        if (!valid) return

        // Simulate network call
        isLoading = true
        viewModelScope.launch {
            delay(5000) // simulate API call
            isLoading = false
            isLoginSuccessful = true
            loginRepository.saveLogin(username, password)
        }
    }
}