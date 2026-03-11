package ru.ivanov.news.data.remote

import retrofit2.http.Query
import retrofit2.http.GET
import ru.ivanov.news.BuildConfig

interface NewsApiService {

    @GET("v2/everything?apiKey=${BuildConfig.NEWS_API_KEY}")
    suspend fun loadArticles(
        @Query("q") topic: String,
        @Query("language") language: String
    ): NewsResponseDto
}