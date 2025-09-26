package com.example.mykmp.navigation

import androidx.compose.animation.Crossfade
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.example.mykmp.AppTheme
import com.example.mykmp.home.ui.HomeScreen
import com.example.mykmp.home.ui.HomeScreenTappableActions
import com.example.mykmp.login.ui.LoginScreen
import com.example.mykmp.splash.ui.SplashScreen
import com.example.mykmp.viewmodel.MainViewModel
import com.example.mykmp.viewmodel.Screen

@Composable
fun AppNavHost(viewModel: MainViewModel) {
    val currentScreen by viewModel.currentScreen.collectAsState()

    AppTheme {
        Crossfade(targetState = currentScreen) { screen ->

            when (screen) {
                is Screen.Login -> LoginScreen(
                    onSignIn = { email ->
                        viewModel.reset(Screen.Home(userEmail = email))
                    }
                )

                is Screen.Home -> HomeScreen(screen.userEmail) {
                    when (it) {
                        HomeScreenTappableActions.logout -> {
                            viewModel.reset(Screen.Login)
                        }
                    }
                }

                is Screen.Splash -> SplashScreen() {
                    viewModel.reset(it)
                }

                is Screen.Default -> {

                }
            }
        }
    }
}