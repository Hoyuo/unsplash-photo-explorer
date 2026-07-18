package me.hoyuo.unsplashphotoexplorer.data.local

interface LocalImageStore {
    suspend fun save(
        id: String,
        url: String,
    ): String

    suspend fun delete(id: String)
}
