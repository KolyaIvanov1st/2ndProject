package ru.ivanov.news.pesentation.screen.settings

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import ru.ivanov.news.R
import ru.ivanov.news.domain.entity.Interval
import ru.ivanov.news.domain.entity.Language

@Composable
fun Language.toReadableFormat(): String {
    return when (this) {
        Language.ENGLISH -> stringResource(R.string.english)
        Language.RUSSIAN -> stringResource(R.string.russian)
        Language.FRENCH -> stringResource(R.string.french)
        Language.GERMAN -> stringResource(R.string.deutsch)
    }
}

@Composable
fun Interval.toReadableFormat(): String {
    return when (this){
        Interval.MIN_15 -> "15 minutes"
        Interval.MIN_30 -> "30 minutes"
        Interval.HOUR_1 -> "1 hour"
        Interval.HOUR_2 -> "2 hour"
        Interval.HOUR_4 -> "4 hour"
        Interval.HOUR_8 -> "8 hour"
        Interval.HOUR_24 -> "24 hour"
    }
}