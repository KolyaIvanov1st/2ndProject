package ru.ivanov.news.domain.usecase

import kotlinx.coroutines.flow.Flow
import ru.ivanov.news.domain.entity.Article
import ru.ivanov.news.domain.repository.NewsRepository
import javax.inject.Inject


class GetArticlesByTopicsUseCase @Inject constructor(
    private val newsRepository: NewsRepository
){

    operator fun invoke(topics: List<String>): Flow<List<Article>> {
        return newsRepository.getArticlesByTopics(topics)
    }
}