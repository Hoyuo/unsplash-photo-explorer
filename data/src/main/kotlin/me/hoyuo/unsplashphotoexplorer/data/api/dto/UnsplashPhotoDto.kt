package me.hoyuo.unsplashphotoexplorer.data.api.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UnsplashPhotoDto(
    val id: String,
    val urls: UnsplashUrlsDto,
    val user: UnsplashUserDto,
    val width: Int,
    val height: Int,
    val color: String? = null,
    val description: String? = null,
    @SerialName("alt_description") val altDescription: String? = null,
)
