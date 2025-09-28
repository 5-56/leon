package com.leonai.mobile

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class LeonApplication : Application() {
    
    override fun onCreate() {
        super.onCreate()
    }
}