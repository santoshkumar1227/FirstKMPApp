package com.example.mykmp

import android.app.Application
import android.content.Context
import com.example.mykmp.data.initPlatform
import initKoin
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin
import sharedViewModelModule

class MyKMPApp : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin()
    }
}

