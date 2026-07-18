package me.hoyuo.unsplashphotoexplorer.domain.repository

import androidx.paging.PagingData
import kotlinx.coroutines.flow.Flow
import me.hoyuo.unsplashphotoexplorer.domain.model.LikedPhoto
import me.hoyuo.unsplashphotoexplorer.domain.model.Photo

interface LikeRepository {
    suspend fun like(photo: Photo): Result<Unit>

    suspend fun unlike(id: String): Result<Unit>

    fun getLikedPhotoList(): Flow<PagingData<LikedPhoto>>

    fun getLikedIds(): Flow<Set<String>>

    fun isLiked(id: String): Flow<Boolean>
}
