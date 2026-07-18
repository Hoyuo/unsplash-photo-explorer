package me.hoyuo.unsplashphotoexplorer.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import kotlinx.coroutines.flow.Flow
import me.hoyuo.unsplashphotoexplorer.data.api.UnsplashApi
import me.hoyuo.unsplashphotoexplorer.data.di.PageSize
import me.hoyuo.unsplashphotoexplorer.data.mapper.runCatchingAppError
import me.hoyuo.unsplashphotoexplorer.data.mapper.toDomain
import me.hoyuo.unsplashphotoexplorer.data.paging.PhotoPagingSource
import me.hoyuo.unsplashphotoexplorer.domain.model.Photo
import me.hoyuo.unsplashphotoexplorer.domain.repository.PhotoRepository
import javax.inject.Inject

class PhotoRepositoryImpl
    @Inject
    constructor(
        private val api: UnsplashApi,
        @PageSize private val pageSize: Int,
    ) : PhotoRepository {
        override fun getPhotos(): Flow<PagingData<Photo>> =
            Pager(
                config =
                    PagingConfig(
                        pageSize = pageSize,
                        initialLoadSize = pageSize,
                        enablePlaceholders = false,
                    ),
                pagingSourceFactory = { PhotoPagingSource(api, pageSize) },
            ).flow

        override suspend fun getPhoto(id: String): Result<Photo> = runCatchingAppError { api.getPhoto(id).toDomain() }
    }
