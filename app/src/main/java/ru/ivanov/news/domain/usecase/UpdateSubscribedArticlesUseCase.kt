package ru.ivanov.news.domain.usecase


import kotlinx.coroutines.flow.first
import ru.ivanov.news.domain.repository.NewsRepository
import ru.ivanov.news.domain.repository.SettingRepository
import javax.inject.Inject


class UpdateSubscribedArticlesUseCase @Inject constructor(
    private val newsRepository: NewsRepository,
    private val settingsRepository: SettingRepository
){

    suspend operator fun invoke(): List<String>{
        val settings = settingsRepository.getSettings().first()
        return newsRepository.updateArticlesForAllSubscription(settings.language)
    }
}