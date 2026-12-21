package com.example.data.Local.DataBase.DI

import androidx.room.Room
import com.example.data.Local.DataBase.NewsAppDataBase
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module


val DataBaseModule = module {
    single {
        Room.databaseBuilder(
            androidContext(),
            NewsAppDataBase::class.java,
            "NewsDataBase"
        )
            .fallbackToDestructiveMigration()
            // Cap the on-disk cache so the app cannot grow unbounded.
            .setMaxSqliteFileSizeBytes(20L * 1024 * 1024)
            .build()
    }
}