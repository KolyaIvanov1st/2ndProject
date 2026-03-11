package ru.ivanov.news.domain.repository

import kotlinx.coroutines.flow.Flow
import ru.ivanov.news.domain.entity.Language
import ru.ivanov.news.domain.entity.Settings

interface SettingRepository {

    fun getSettings(): Flow<Settings>

    suspend fun updateLanguage(language: Language)

    suspend fun updateInterval(minutes: Int)

    suspend fun updateNotificationsEnabled(enabled: Boolean)

    suspend fun updateWifiOnly(wifiInfo: Boolean)
}