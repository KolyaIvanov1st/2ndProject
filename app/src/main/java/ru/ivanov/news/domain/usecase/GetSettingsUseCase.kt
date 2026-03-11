package ru.ivanov.news.domain.usecase

import jakarta.inject.Inject
import ru.ivanov.news.domain.repository.SettingRepository

class GetSettingsUseCase @Inject constructor(
    private val settingsRepository: SettingRepository
){

    operator fun invoke() = settingsRepository.getSettings()
}