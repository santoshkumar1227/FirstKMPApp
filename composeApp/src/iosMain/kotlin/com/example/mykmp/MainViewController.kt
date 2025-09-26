package com.example.mykmp

import androidx.compose.ui.window.ComposeUIViewController
import com.example.mykmp.viewmodel.MainViewModel
import initKoin
import org.koin.mp.KoinPlatform.getKoin

fun MainViewController() = ComposeUIViewController {
    initKoin()
    val viewModel: MainViewModel = getKoin().get()
    App(viewModel)
}