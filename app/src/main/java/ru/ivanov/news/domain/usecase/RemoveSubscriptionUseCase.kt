package ru.ivanov.news.domain.usecase

import android.adservices.topics.Topic
import ru.ivanov.news.domain.repository.NewsRepository
import javax.inject.Inject


class RemoveSubscriptionUseCase @Inject constructor(
    private val newsRepository: NewsRepository
){

    suspend operator fun invoke(topic: String){
        newsRepository.removeSubscription(topic)
    }
}