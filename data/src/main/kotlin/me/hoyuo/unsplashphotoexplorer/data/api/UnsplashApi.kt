package me.hoyuo.unsplashphotoexplorer.data.api

import me.hoyuo.unsplashphotoexplorer.data.api.dto.UnsplashPhotoDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface UnsplashApi {
    @GET("photos")
    suspend fun getPhotos(
        @Query("page") page: Int,
        @Query("per_page") perPage: Int,
    ): List<UnsplashPhotoDto>

    @GET("photos/{id}")
    suspend fun getPhoto(
        @Path("id") id: String,
    ): UnsplashPhotoDto
}
