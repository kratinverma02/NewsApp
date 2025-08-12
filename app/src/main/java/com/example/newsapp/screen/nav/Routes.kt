package com.example.newsapp.screen.nav

import com.example.newsapp.network.Source
import kotlinx.serialization.Serializable

sealed class Routes{

    @Serializable
    object MainScreenRoutes

    @Serializable
    data class DetailsScreenRoutes(
        val title : String,
        val desc : String,
        val imageUrl : String,
        val content : String,
        val url : String,
        val author : String
    )
}