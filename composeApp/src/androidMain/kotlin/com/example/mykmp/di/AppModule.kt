package com.example.mykmp.di

import com.example.mykmp.data.AndroidUserPreferences
import com.example.mykmp.data.UserPreferences
import com.example.mykmp.login.data.LoginRepository
import org.koin.dsl.module

val userRepoModule = module {
    single<UserPreferences> { AndroidUserPreferences(get()) } // Android-only
    single { LoginRepository(get()) } // common
}