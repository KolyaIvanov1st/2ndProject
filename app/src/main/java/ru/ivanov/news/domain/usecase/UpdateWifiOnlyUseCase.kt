package ru.ivanov.news.domain.usecase

import android.net.wifi.WifiInfo
import jakarta.inject.Inject
import ru.ivanov.news.domain.entity.Language
import ru.ivanov.news.domain.repository.SettingRepository

class UpdateWifiOnlyUseCase @Inject constructor(
    private val settingsRepository: SettingRepository
){

    suspend operator fun invoke(wifiOnly: Boolean){
        settingsRepository.updateWifiOnly(wifiOnly)
    }
}