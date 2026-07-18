package me.hoyuo.unsplashphotoexplorer.domain.model

data class Photo(
    val id: String,
    val urls: PhotoUrls,
    val user: PhotoUser,
    val width: Int,
    val height: Int,
    val color: String?,
    val description: String?,
)
