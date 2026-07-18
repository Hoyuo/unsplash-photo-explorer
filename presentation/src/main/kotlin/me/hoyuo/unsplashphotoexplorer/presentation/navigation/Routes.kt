package me.hoyuo.unsplashphotoexplorer.presentation.navigation

import kotlinx.serialization.Serializable

@Serializable
data object PhotoListRoute

@Serializable
data class PhotoDetailRoute(
    val id: String,
)

@Serializable
data object LikesRoute
