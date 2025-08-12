package com.example.newsapp.network

data class NewsModals(
    val articles: List<Article>,
    val status: String,
    val totalResults: Int
)