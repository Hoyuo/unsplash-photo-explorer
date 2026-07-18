package me.hoyuo.unsplashphotoexplorer.data.mapper

import me.hoyuo.unsplashphotoexplorer.data.db.entity.LikedPhotoEntity
import me.hoyuo.unsplashphotoexplorer.domain.model.LikedPhoto
import me.hoyuo.unsplashphotoexplorer.domain.model.Photo

fun Photo.toLikedEntity(
    localImagePath: String,
    likedAt: Long,
): LikedPhotoEntity =
    LikedPhotoEntity(
        id = id,
        name = user.name,
        username = user.username,
        width = width,
        height = height,
        color = color,
        description = description,
        localImagePath = localImagePath,
        likedAt = likedAt,
    )

fun LikedPhotoEntity.toDomain(): LikedPhoto =
    LikedPhoto(
        id = id,
        name = name,
        userName = username,
        width = width,
        height = height,
        color = color,
        description = description,
        localImagePath = localImagePath,
        likedAt = likedAt,
    )
