package ru.ivanov.news.domain.usecase

import jakarta.inject.Inject
import ru.ivanov.news.domain.entity.Language
import ru.ivanov.news.domain.repository.SettingRepository

class UpdateLanguageUseCase @Inject constructor(
    private val settingsRepository: SettingRepository
){

    suspend operator fun invoke(language: Language){
        settingsRepository.updateLanguage(language)
    }
}