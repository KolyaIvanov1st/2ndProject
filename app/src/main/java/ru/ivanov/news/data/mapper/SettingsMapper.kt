package ru.ivanov.news.data.mapper

import ru.ivanov.news.domain.entity.RefreshConfig
import ru.ivanov.news.domain.entity.Settings

fun Settings.toRefreshConfig(): RefreshConfig{
    return RefreshConfig(language,interval,wifiOnly)
}