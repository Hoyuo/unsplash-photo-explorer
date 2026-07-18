package me.hoyuo.unsplashphotoexplorer.domain.model

data class LikedPhoto(
    val id: String,
    val name: String,
    val userName: String,
    val width: Int,
    val height: Int,
    val color: String?,
    val description: String?,
    val localImagePath: String,
    val likedAt: Long,
)
