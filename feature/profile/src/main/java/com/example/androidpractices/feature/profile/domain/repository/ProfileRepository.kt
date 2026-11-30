package com.example.androidpractices.feature.profile.domain.repository

import com.example.androidpractices.feature.profile.domain.model.UserProfile
import kotlinx.coroutines.flow.Flow

/** Данные профиля. Переживают перезапуск приложения. */
internal interface ProfileRepository {

    val profile: Flow<UserProfile>

    suspend fun save(profile: UserProfile)
}
