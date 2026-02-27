package com.example.lolbet

import android.app.Application

class LoLBetApplication : Application() {
    
    override fun onCreate() {
        super.onCreate()
        // Application setup will go here
        // Our DI container (AppContainer) is initialized lazily when first accessed
    }
}