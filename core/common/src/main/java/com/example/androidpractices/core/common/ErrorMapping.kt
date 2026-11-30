package com.example.androidpractices.core.common

import java.io.IOException
import java.net.SocketTimeoutException

/**
 * Общая часть перевода исключений в [LoadException]: сеть и таймауты.
 * Ошибки конкретных библиотек (Retrofit, сериализация) модули разбирают сами
 * и передают сюда всё остальное.
 */
fun Throwable.toLoadException(): LoadException = when (this) {
    is LoadException -> this
    is SocketTimeoutException -> LoadException.Timeout(this)
    is IOException -> LoadException.NoConnection(this)
    else -> LoadException.Unknown(this)
}
