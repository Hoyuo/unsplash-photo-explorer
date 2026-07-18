package me.hoyuo.unsplashphotoexplorer.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.map
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import me.hoyuo.unsplashphotoexplorer.data.db.LikedPhotoDao
import me.hoyuo.unsplashphotoexplorer.data.di.PageSize
import me.hoyuo.unsplashphotoexplorer.data.local.LocalImageStore
import me.hoyuo.unsplashphotoexplorer.data.mapper.runCatchingAppError
import me.hoyuo.unsplashphotoexplorer.data.mapper.toDomain
import me.hoyuo.unsplashphotoexplorer.data.mapper.toLikedEntity
import me.hoyuo.unsplashphotoexplorer.domain.model.LikedPhoto
import me.hoyuo.unsplashphotoexplorer.domain.model.Photo
import me.hoyuo.unsplashphotoexplorer.domain.repository.LikeRepository
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException

class LikeRepositoryImpl
    @Inject
    constructor(
        private val dao: LikedPhotoDao,
        private val imageStore: LocalImageStore,
        @PageSize private val pageSize: Int,
    ) : LikeRepository {
        private val mutex = Mutex()

        override suspend fun like(photo: Photo): Result<Unit> =
            runCatchingAppError {
                mutex.withLock { likeInternal(photo) }
            }

        override suspend fun unlike(id: String): Result<Unit> =
            runCatchingAppError {
                mutex.withLock { unlikeInternal(id) }
            }

        override fun getLikedPhotoList(): Flow<PagingData<LikedPhoto>> =
            Pager(
                config =
                    PagingConfig(
                        initialLoadSize = pageSize,
                        pageSize = pageSize,
                        enablePlaceholders = false,
                    ),
                pagingSourceFactory = { dao.getAll() },
            ).flow.map { pagingData ->
                pagingData.map { entity -> entity.toDomain() }
            }

        override fun getLikedIds(): Flow<Set<String>> = dao.getLikedIds().map { it.toSet() }

        override fun isLiked(id: String): Flow<Boolean> = dao.isLiked(id)

        private suspend fun likeInternal(photo: Photo) {
            val path = imageStore.save(photo.id, photo.urls.small)
            try {
                dao.insert(
                    photo.toLikedEntity(
                        localImagePath = path,
                        likedAt = System.currentTimeMillis(),
                    ),
                )
            } catch (e: Exception) {
                imageStore.delete(photo.id)
                throw e
            }
        }

        private suspend fun unlikeInternal(id: String) {
            dao.deleteById(id)
            try {
                imageStore.delete(id)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
            }
        }
    }
