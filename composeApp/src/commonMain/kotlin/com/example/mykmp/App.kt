package com.example.mykmp

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import com.example.mykmp.navigation.AppNavHost
import com.example.mykmp.viewmodel.MainViewModel
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App(viewModel: MainViewModel) {
    AppTheme {
        AppNavHost(viewModel)
    }
}