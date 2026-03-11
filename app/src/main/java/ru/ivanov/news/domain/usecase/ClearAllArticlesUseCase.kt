package ru.ivanov.news.domain.usecase

import ru.ivanov.news.domain.repository.NewsRepository
import javax.inject.Inject


class ClearAllArticlesUseCase @Inject constructor(
    private val newsRepository: NewsRepository
){

    suspend operator fun invoke(topics: List<String>) {
        newsRepository.clearAllArticles(topics)
    }
}