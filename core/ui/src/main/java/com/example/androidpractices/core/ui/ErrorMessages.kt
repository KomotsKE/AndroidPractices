package com.example.androidpractices.core.ui

import com.example.androidpractices.core.common.LoadException

/** Текст ошибки для пользователя. */
fun Throwable.toUserMessage(): String = when (this) {
    is LoadException.NoConnection -> "Нет подключения к интернету. Проверьте сеть и повторите попытку"
    is LoadException.Timeout -> "Сервер не ответил вовремя. Повторите попытку"
    is LoadException.Server -> "Ошибка сервера (код $code). Попробуйте позже"
    is LoadException.Parsing -> "Не удалось разобрать ответ сервера"
    else -> "Не удалось загрузить данные"
}
