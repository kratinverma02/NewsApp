package com.example.newsapp.viewModels

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.newsapp.network.NewsModals
import com.example.newsapp.repo.Repo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class NewsViewModels() : ViewModel() {
    val res = mutableStateOf<NewsModals?>(null)

    val repo = Repo()

    init {
        fetchData()
    }

    fun fetchData(){
        viewModelScope.launch(Dispatchers.IO){
            res.value  =repo.fetchNewsFromApi().body()
        }
    }
}