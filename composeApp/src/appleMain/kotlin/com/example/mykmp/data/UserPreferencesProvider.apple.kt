package com.example.mykmp.data

actual fun provideUserPreferences(): UserPreferences = IOSUserPreferences()
