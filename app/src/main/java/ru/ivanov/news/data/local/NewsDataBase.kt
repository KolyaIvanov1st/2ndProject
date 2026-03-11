package ru.ivanov.news.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [ArticleDbModel::class, SubscriptionDbModel::class],
    version = 5,
    exportSchema = false,
)
abstract class NewsDataBase: RoomDatabase() {

    abstract fun newsDao(): NewsDao
}