package ru.ivanov.news.pesentation

import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContract
import androidx.activity.result.contract.ActivityResultContracts

import dagger.hilt.android.AndroidEntryPoint
import ru.ivanov.news.pesentation.navigation.NavGraph
import ru.ivanov.news.pesentation.screen.settings.SettingScreen
import ru.ivanov.news.pesentation.screen.subscriptions.SubscriptionsScreen
import ru.ivanov.news.pesentation.ui.theme.NewsTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NewsTheme {
                NavGraph()
            }
        }
    }
}