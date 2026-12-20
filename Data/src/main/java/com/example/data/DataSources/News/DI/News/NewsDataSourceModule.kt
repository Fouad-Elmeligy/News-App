package com.example.data.DataSources.News.DI.News

import com.example.data.DataSources.News.Local.NewsLocalDataSourceImpl
import com.example.data.DataSources.News.NewsLocalDataSource
import com.example.data.DataSources.News.NewsRemoteDataSource
import com.example.data.DataSources.News.Remote.NewsRemoteDataSourceImpl
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val NewsDataSourceModule = module {
    singleOf(::NewsLocalDataSourceImpl) bind NewsLocalDataSource::class
    singleOf(::NewsRemoteDataSourceImpl) bind NewsRemoteDataSource::class
}
