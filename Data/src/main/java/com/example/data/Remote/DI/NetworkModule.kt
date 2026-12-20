package com.example.data.Remote.DI

import android.util.Log
import com.example.data.BuildConfig
import com.example.data.Remote.API.NewsService
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


val NetworkModule = module {

    single {
        HttpLoggingInterceptor { message ->
            Log.d("API", message)
        }.apply {
            level = if (BuildConfig.DEBUG) {
                HttpLoggingInterceptor.Level.BODY
            } else {
                HttpLoggingInterceptor.Level.NONE
            }
        }
    }

    single {
        GsonConverterFactory.create()
    }

    single {
        Interceptor { chain ->
            val apiKey = BuildConfig.NEWS_API_KEY
            if (apiKey.isBlank()) {
                Log.e(
                    "NetworkModule",
                    "NEWS_API_KEY is missing. Add NEWS_API_KEY=your_key to local.properties"
                )
            }
            val newUrl = chain.request().url.newBuilder()
                .addQueryParameter("apiKey", apiKey)
                .build()
            val newRequest = chain.request().newBuilder()
                .url(newUrl)
                .build()
            chain.proceed(newRequest)
        }
    }

    single {
        OkHttpClient.Builder()
            .addInterceptor(get<Interceptor>())
            .addInterceptor(get<HttpLoggingInterceptor>())
            .build()
    }

    single {
        Retrofit.Builder()
            .baseUrl("https://newsapi.org/v2/")
            .addConverterFactory(get<GsonConverterFactory>())
            .client(get<OkHttpClient>())
            .build()
    }

    single {
        get<Retrofit>().create(NewsService::class.java)
    }
}
