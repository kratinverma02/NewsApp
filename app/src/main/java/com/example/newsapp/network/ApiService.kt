package com.example.newsapp.network

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("top-headlines")
    suspend fun getTopHeadLines(
        @Query("country") country : String ="us",
        @Query("category") category : String ="business",
        @Query("apiKey") apiKey : String ="5c578564e7d8479aa4c7767858a4975c"

    ) : Response<NewsModals>
}