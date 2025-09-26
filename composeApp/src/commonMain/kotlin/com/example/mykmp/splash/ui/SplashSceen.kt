package com.example.mykmp.splash.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.mykmp.Dimens
import com.example.mykmp.splash.viewmodel.SplashViewModel
import com.example.mykmp.viewmodel.Screen
import kotlinx.coroutines.delay
import mykmp.composeapp.generated.resources.Res
import mykmp.composeapp.generated.resources.app_logo
import mykmp.composeapp.generated.resources.splash_logo
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.koinInject

@Preview
@Composable
fun SplashScreen(splashViewModel: SplashViewModel = koinInject(), nextScreen: (Screen) -> Unit) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(Res.drawable.splash_logo),
            contentDescription = stringResource(Res.string.app_logo),
            modifier = Modifier.size(Dimens.dimen120)
        )
    }
    // Launch once
    LaunchedEffect(Unit) {
        splashViewModel.checkLogin() // check stored username
        delay(2000) // splash delay

        splashViewModel.nextScreen.let { screen ->
            nextScreen.invoke(screen) // navigate to Login or Home
        }
    }
}
