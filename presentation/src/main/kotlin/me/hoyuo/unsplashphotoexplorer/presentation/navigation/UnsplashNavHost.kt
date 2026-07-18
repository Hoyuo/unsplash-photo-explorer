package me.hoyuo.unsplashphotoexplorer.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import me.hoyuo.unsplashphotoexplorer.presentation.list.PhotoListScreen

@Composable
fun UnsplashNavHost() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = PhotoListRoute) {
        composable<PhotoListRoute> {
            PhotoListScreen(
                onPhotoClick = { },
                onLikesClick = { },
            )
        }
    }
}
