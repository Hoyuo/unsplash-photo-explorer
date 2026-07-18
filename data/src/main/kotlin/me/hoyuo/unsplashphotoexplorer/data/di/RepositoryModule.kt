package me.hoyuo.unsplashphotoexplorer.data.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import me.hoyuo.unsplashphotoexplorer.data.local.LocalImageStore
import me.hoyuo.unsplashphotoexplorer.data.local.LocalImageStoreImpl
import me.hoyuo.unsplashphotoexplorer.data.repository.LikeRepositoryImpl
import me.hoyuo.unsplashphotoexplorer.data.repository.PhotoRepositoryImpl
import me.hoyuo.unsplashphotoexplorer.domain.repository.LikeRepository
import me.hoyuo.unsplashphotoexplorer.domain.repository.PhotoRepository
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindPhotoRepository(impl: PhotoRepositoryImpl): PhotoRepository

    @Binds
    @Singleton
    abstract fun bindLikeRepository(impl: LikeRepositoryImpl): LikeRepository

    @Binds
    @Singleton
    abstract fun bindLocalImageStore(impl: LocalImageStoreImpl): LocalImageStore
}
