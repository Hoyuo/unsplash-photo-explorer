package me.hoyuo.unsplashphotoexplorer.data.db

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow
import me.hoyuo.unsplashphotoexplorer.data.db.entity.LikedPhotoEntity

@Dao
interface LikedPhotoDao {
    @Query("SELECT * FROM liked_photos WHERE id = :id")
    suspend fun getById(id: String): LikedPhotoEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entity: LikedPhotoEntity)

    @Query("DELETE FROM liked_photos WHERE id = :id")
    suspend fun deleteById(id: String)

    @Query("SELECT EXISTS(SELECT 1 FROM liked_photos WHERE id = :id)")
    suspend fun exists(id: String): Boolean

    @Query("SELECT * FROM liked_photos ORDER BY likedAt DESC")
    fun getAll(): PagingSource<Int, LikedPhotoEntity>

    @Query("SELECT id FROM liked_photos")
    fun getLikedIds(): Flow<List<String>>

    @Query("SELECT EXISTS(SELECT 1 FROM liked_photos WHERE id = :id)")
    fun isLiked(id: String): Flow<Boolean>
}
