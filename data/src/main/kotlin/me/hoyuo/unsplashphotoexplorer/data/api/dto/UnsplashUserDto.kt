package me.hoyuo.unsplashphotoexplorer.data.api.dto

import kotlinx.serialization.Serializable

@Serializable
data class UnsplashUserDto(
    val name: String,
    val username: String,
)
