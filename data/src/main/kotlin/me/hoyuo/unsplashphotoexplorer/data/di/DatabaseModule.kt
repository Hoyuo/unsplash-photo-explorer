package me.hoyuo.unsplashphotoexplorer.data.di

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import me.hoyuo.unsplashphotoexplorer.data.db.AppDatabase
import me.hoyuo.unsplashphotoexplorer.data.db.LikedPhotoDao
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideAppDatabase(
        @ApplicationContext context: Context,
    ): AppDatabase = Room.databaseBuilder(context, AppDatabase::class.java, "unsplash.db").build()

    @Provides
    fun provideLikedPhotoDao(database: AppDatabase): LikedPhotoDao = database.likedPhotoDao()
}
