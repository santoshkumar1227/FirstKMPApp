package com.example.mykmp.viewmodel

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

sealed class Screen {
    data object Splash : Screen()
    data object Login : Screen()
    data class Home(val userEmail: String) : Screen()

    data object Default : Screen()
}

class MainViewModel() {
    private val screenQueue = ArrayDeque<Screen>()

    private val _currentScreen = MutableStateFlow<Screen>(Screen.Splash)
    val currentScreen: StateFlow<Screen> = _currentScreen

    init {
        // start with Splash
        reset(Screen.Splash)
    }

    fun navigate(screen: Screen) {
        screenQueue.addLast(screen)
        updateCurrentScreen()
    }

    fun popBackStack() {
        if (screenQueue.isNotEmpty()) {
            screenQueue.removeLast()
            updateCurrentScreen()
        }
    }

    fun canPop() = screenQueue.size > 1

    fun reset(screen: Screen) {
        screenQueue.clear()
        screenQueue.add(screen)
        updateCurrentScreen()
    }

    private fun updateCurrentScreen() {
        _currentScreen.update { screenQueue.lastOrNull() ?: Screen.Default }
    }
}
