package com.example.androidpractices.feature.profile.domain.usecase

import com.example.androidpractices.feature.profile.domain.model.DownloadedFile
import com.example.androidpractices.feature.profile.domain.repository.ProfileFilesRepository

internal class DownloadResumeUseCase(private val repository: ProfileFilesRepository) {
    suspend operator fun invoke(url: String): DownloadedFile = repository.downloadResume(url)
}
