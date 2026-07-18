package me.hoyuo.unsplashphotoexplorer.data.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object PagingModule {
    @Provides
    @PageSize
    fun provideLikedPhotoPageSize(): Int = 20
}
