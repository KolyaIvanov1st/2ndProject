package ru.ivanov.news.domain.usecase

import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import ru.ivanov.news.data.mapper.toRefreshConfig
import ru.ivanov.news.domain.repository.NewsRepository
import ru.ivanov.news.domain.repository.SettingRepository
import javax.inject.Inject

class StartRefreshDataUseCase @Inject constructor(
    private val newsRepository: NewsRepository,
    private val settingRepository: SettingRepository
){

    suspend operator fun invoke(){
        settingRepository.getSettings()
            .map { it.toRefreshConfig() }
            .distinctUntilChanged()
            .onEach {newsRepository.startBackgroundRefresh(it) }
            .collect()
    }

}