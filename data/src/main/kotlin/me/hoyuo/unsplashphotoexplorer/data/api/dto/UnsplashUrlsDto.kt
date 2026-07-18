package me.hoyuo.unsplashphotoexplorer.data.api.dto

import kotlinx.serialization.Serializable

@Serializable
data class UnsplashUrlsDto(
    val raw: String,
    val full: String,
    val regular: String,
    val small: String,
    val thumb: String,
)
