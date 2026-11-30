package com.example.androidpractices.feature.profile.domain.repository

import com.example.androidpractices.feature.profile.domain.model.ClassTime

/** Планирует уведомление о начале любимой пары. */
internal interface ClassReminderScheduler {

    /**
     * Ставит напоминание на ближайшее [time] (сегодня или, если время прошло, завтра)
     * и заменяет предыдущее. [ownerName] — имя из профиля для текста уведомления.
     * Возвращает момент срабатывания в миллисекундах.
     */
    fun schedule(time: ClassTime, ownerName: String): Long
}
