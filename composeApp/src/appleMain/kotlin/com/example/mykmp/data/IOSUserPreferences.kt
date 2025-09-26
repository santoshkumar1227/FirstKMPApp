package com.example.mykmp.data

import platform.Foundation.NSUserDefaults

class IOSUserPreferences : UserPreferences {
    private val defaults = NSUserDefaults.standardUserDefaults

    override suspend fun saveUsername(username: String) {
        defaults.setObject(username, forKey = "username")
    }

    override suspend fun getUsername(): String? {
        return defaults.stringForKey("username")
    }

    override suspend fun savePassword(password: String) {
        defaults.setObject(password, forKey = "password")
    }

    override suspend fun getPassword(): String? {
        return defaults.stringForKey("password")
    }
}
