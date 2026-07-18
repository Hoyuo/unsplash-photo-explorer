package me.hoyuo.unsplashphotoexplorer.domain.repository

import androidx.paging.PagingData
import kotlinx.coroutines.flow.Flow
import me.hoyuo.unsplashphotoexplorer.domain.model.Photo

interface PhotoRepository {
    fun getPhotos(): Flow<PagingData<Photo>>

    suspend fun getPhoto(id: String): Result<Photo>
}
