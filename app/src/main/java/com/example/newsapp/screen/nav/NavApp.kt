package com.example.newsapp.screen.nav

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.newsapp.screen.DetailsScreen
import com.example.newsapp.screen.HomeScreen
import com.example.newsapp.viewModels.NewsViewModels

@Composable

fun NavApp(viewModels: NewsViewModels){
    val navController = rememberNavController()

    NavHost(navController= navController, startDestination = Routes.MainScreenRoutes) {

        composable<Routes.MainScreenRoutes> {
            HomeScreen(viewModels=viewModels, navController =navController)
        }

        composable<Routes.DetailsScreenRoutes> {
            val data =it.toRoute<Routes.DetailsScreenRoutes>()
            DetailsScreen(
                title =data.title,
                desc =data.desc,
                content = data.content,
                imageUrl = data.imageUrl,
                url = data.url,
                author =data.author
            )
        }
    }
}