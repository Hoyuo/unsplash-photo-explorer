package me.hoyuo.unsplashphotoexplorer.data.mapper

import me.hoyuo.unsplashphotoexplorer.data.api.dto.UnsplashPhotoDto
import me.hoyuo.unsplashphotoexplorer.data.api.dto.UnsplashUrlsDto
import me.hoyuo.unsplashphotoexplorer.data.api.dto.UnsplashUserDto
import me.hoyuo.unsplashphotoexplorer.domain.model.Photo
import me.hoyuo.unsplashphotoexplorer.domain.model.PhotoUrls
import me.hoyuo.unsplashphotoexplorer.domain.model.PhotoUser

fun UnsplashPhotoDto.toDomain(): Photo =
    Photo(
        id = id,
        urls = urls.toDomain(),
        user = user.toDomain(),
        width = width,
        height = height,
        color = color,
        description = description ?: altDescription,
    )

private fun UnsplashUrlsDto.toDomain(): PhotoUrls =
    PhotoUrls(
        raw = raw,
        full = full,
        regular = regular,
        small = small,
        thumb = thumb,
    )

private fun UnsplashUserDto.toDomain(): PhotoUser =
    PhotoUser(
        name = name,
        username = username,
    )
