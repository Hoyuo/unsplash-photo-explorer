package me.hoyuo.unsplashphotoexplorer.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import kotlinx.coroutines.flow.Flow
import me.hoyuo.unsplashphotoexplorer.data.api.UnsplashApi
import me.hoyuo.unsplashphotoexplorer.data.mapper.runCatchingAppError
import me.hoyuo.unsplashphotoexplorer.data.mapper.toDomain
import me.hoyuo.unsplashphotoexplorer.data.paging.PhotoPagingSource
import me.hoyuo.unsplashphotoexplorer.domain.model.Photo
import me.hoyuo.unsplashphotoexplorer.domain.repository.PhotoRepository
import javax.inject.Inject

private const val PAGE_SIZE = 20

class PhotoRepositoryImpl
    @Inject
    constructor(
        private val api: UnsplashApi,
    ) : PhotoRepository {
        override fun getPhotos(): Flow<PagingData<Photo>> =
            Pager(
                config =
                    PagingConfig(
                        pageSize = PAGE_SIZE,
                        initialLoadSize = PAGE_SIZE,
                        enablePlaceholders = false,
                    ),
                pagingSourceFactory = { PhotoPagingSource(api, PAGE_SIZE) },
            ).flow

        override suspend fun getPhoto(id: String): Result<Photo> = runCatchingAppError { api.getPhoto(id).toDomain() }
    }
