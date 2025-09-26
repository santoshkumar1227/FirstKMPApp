package com.example.mykmp

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.mykmp.data.AndroidUserPreferences
import com.example.mykmp.data.initPlatform
import com.example.mykmp.di.userRepoModule
import com.example.mykmp.viewmodel.MainViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.compose.koinInject
import org.koin.core.context.startKoin

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        //enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        initPlatform(this@MainActivity)

        setContent {
            // Koin integration for Compose
            val viewModel: MainViewModel = koinInject()

            App(viewModel)

            // Observe back press
            BackHandler {
                val canGoBack = viewModel.canPop()
                if (canGoBack) {
                    viewModel.popBackStack()
                } else {
                    // minimize app instead of crashing
                    moveTaskToBack(true)
                }
            }
        }
    }
}
