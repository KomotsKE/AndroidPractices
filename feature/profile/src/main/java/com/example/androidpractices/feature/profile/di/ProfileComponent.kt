package com.example.androidpractices.feature.profile.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import com.example.androidpractices.feature.profile.data.ProfileFilesRepositoryImpl
import com.example.androidpractices.feature.profile.data.ProfileRepositoryImpl
import com.example.androidpractices.feature.profile.domain.repository.ClassReminderScheduler
import com.example.androidpractices.feature.profile.domain.repository.ProfileFilesRepository
import com.example.androidpractices.feature.profile.domain.repository.ProfileRepository
import com.example.androidpractices.feature.profile.domain.usecase.DownloadResumeUseCase
import com.example.androidpractices.feature.profile.notifications.AlarmClassReminderScheduler
import com.example.androidpractices.feature.profile.notifications.ClassReminderNotifier
import okhttp3.OkHttpClient
import java.util.concurrent.TimeUnit

/** DataStore должен быть единственным на файл — поэтому делегат на уровне файла. */
private val Context.profileDataStore: DataStore<Preferences> by preferencesDataStore(
    name = ProfileRepositoryImpl.DATASTORE_NAME,
)

/**
 * Зависимости модуля профиля. Модуль ничего не знает про app и его ServiceLocator,
 * поэтому собирает свои зависимости сам. Снаружи доступен только [init] —
 * его вызывает Application при старте.
 */
object ProfileComponent {

    private lateinit var appContext: Context

    fun init(context: Context) {
        appContext = context.applicationContext
        ClassReminderNotifier.createChannel(appContext)
    }

    /** Для файлов отдельный клиент с долгим чтением: резюме может быть большим. */
    private val downloadClient by lazy {
        OkHttpClient.Builder()
            .connectTimeout(15, TimeUnit.SECONDS)
            .readTimeout(60, TimeUnit.SECONDS)
            .build()
    }

    internal val profileRepository: ProfileRepository by lazy { ProfileRepositoryImpl(appContext.profileDataStore) }
    internal val profileFilesRepository: ProfileFilesRepository by lazy {
        ProfileFilesRepositoryImpl(appContext, downloadClient)
    }
    internal val downloadResume by lazy { DownloadResumeUseCase(profileFilesRepository) }
    internal val classReminderScheduler: ClassReminderScheduler by lazy { AlarmClassReminderScheduler(appContext) }
}
