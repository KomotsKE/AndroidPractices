package com.example.androidpractices.data.remote

import com.example.androidpractices.core.common.LoadException
import com.example.androidpractices.core.common.toLoadException
import kotlinx.serialization.SerializationException
import retrofit2.HttpException

/** Превращает исключения Retrofit/OkHttp/сериализации в доменные [LoadException]. */
fun Throwable.toDomainException(): LoadException = when (this) {
    is HttpException -> LoadException.Server(code(), this)
    is SerializationException -> LoadException.Parsing(this)
    else -> toLoadException()
}
