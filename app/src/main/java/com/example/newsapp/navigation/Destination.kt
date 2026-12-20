package com.example.newsapp.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface Destination {

    @Serializable
    data object Splash : Destination

    @Serializable
    data object Categories : Destination

    @Serializable
    data class News(val categoryApiId: String) : Destination
}
