package com.example.mykmp.data

import android.content.Context

private lateinit var appContext: Context

fun initPlatform(context: Context) {
    appContext = context
}

actual fun provideUserPreferences(): UserPreferences = AndroidUserPreferences(appContext)
