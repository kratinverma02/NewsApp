package com.example.newsapp.repo

import com.example.newsapp.network.NewsModals
import com.example.newsapp.network.RetrofitClient
import retrofit2.Response

class Repo {
    suspend fun fetchNewsFromApi() : Response<NewsModals>{
        return RetrofitClient.retrofit.getTopHeadLines()
    }
}