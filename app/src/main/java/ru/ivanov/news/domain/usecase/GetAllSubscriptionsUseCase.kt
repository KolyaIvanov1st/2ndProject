package ru.ivanov.news.domain.usecase

import ru.ivanov.news.domain.repository.NewsRepository
import javax.inject.Inject


class GetAllSubscriptionsUseCase @Inject constructor(
    private val newsRepository: NewsRepository
){

    operator fun invoke() = newsRepository.getAllSubscriptions()
}