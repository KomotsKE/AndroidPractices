package com.example.androidpractices.core.common

/**
 * Ошибки получения данных в терминах домена. Текст для пользователя
 * определяется на слое представления, здесь только причина.
 */
sealed class LoadException(cause: Throwable? = null) : Exception(cause) {
    /** Нет интернета / не удалось достучаться до сервера. */
    class NoConnection(cause: Throwable? = null) : LoadException(cause)

    /** Сервер не ответил вовремя. */
    class Timeout(cause: Throwable? = null) : LoadException(cause)

    /** Сервер ответил HTTP-ошибкой (4xx/5xx). */
    class Server(val code: Int, cause: Throwable? = null) : LoadException(cause)

    /** Ответ пришёл, но не соответствует ожидаемому формату. */
    class Parsing(cause: Throwable? = null) : LoadException(cause)

    class Unknown(cause: Throwable? = null) : LoadException(cause)
}
