package com.example.androidpractices.feature.profile.domain.model

/** Скачанный файл, который можно передать стороннему приложению для просмотра. */
internal data class DownloadedFile(
    val contentUri: String,
    val mimeType: String,
)
