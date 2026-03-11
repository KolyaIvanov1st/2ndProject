package ru.ivanov.news.domain.usecase

import jakarta.inject.Inject
import ru.ivanov.news.domain.entity.Interval
import ru.ivanov.news.domain.repository.SettingRepository

class UpdateIntervalUseCase @Inject constructor(
    private val settingsRepository: SettingRepository
){

    suspend operator fun invoke(interval: Interval) {
        settingsRepository.updateInterval(interval.minutes)
    }
}