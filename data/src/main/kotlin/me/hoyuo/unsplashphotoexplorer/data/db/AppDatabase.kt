package me.hoyuo.unsplashphotoexplorer.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import me.hoyuo.unsplashphotoexplorer.data.db.entity.LikedPhotoEntity

@Database(entities = [LikedPhotoEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun likedPhotoDao(): LikedPhotoDao
}
