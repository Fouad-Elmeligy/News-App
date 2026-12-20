package com.example.newsapp.di

import com.example.newsapp.presentation.screen.news.NewsViewModel
import org.koin.androidx.viewmodel.dsl.viewModelOf
import org.koin.dsl.module

val viewModelModule = module {
    viewModelOf(::NewsViewModel)
}
