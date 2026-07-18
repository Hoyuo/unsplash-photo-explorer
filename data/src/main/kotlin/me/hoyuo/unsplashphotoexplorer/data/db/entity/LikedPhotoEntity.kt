package me.hoyuo.unsplashphotoexplorer.data.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "liked_photos")
data class LikedPhotoEntity(
    @PrimaryKey val id: String,
    val name: String,
    val username: String,
    val width: Int,
    val height: Int,
    val color: String?,
    val description: String?,
    val localImagePath: String,
    val likedAt: Long,
)
