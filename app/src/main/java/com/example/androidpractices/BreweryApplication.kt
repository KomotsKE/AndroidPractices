package com.example.androidpractices

import android.app.Application
import com.example.androidpractices.di.ServiceLocator
import com.example.androidpractices.feature.profile.di.ProfileComponent

class BreweryApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        ServiceLocator.init(this)
        // Модуль профиля собирает свои зависимости сам и создаёт канал уведомлений.
        ProfileComponent.init(this)
    }
}
