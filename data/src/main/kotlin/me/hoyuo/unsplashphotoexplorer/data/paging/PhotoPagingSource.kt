package me.hoyuo.unsplashphotoexplorer.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import me.hoyuo.unsplashphotoexplorer.data.api.UnsplashApi
import me.hoyuo.unsplashphotoexplorer.data.mapper.toAppError
import me.hoyuo.unsplashphotoexplorer.data.mapper.toDomain
import me.hoyuo.unsplashphotoexplorer.domain.model.AppException
import me.hoyuo.unsplashphotoexplorer.domain.model.Photo
import kotlin.coroutines.cancellation.CancellationException

class PhotoPagingSource(
    private val api: UnsplashApi,
    private val pageSize: Int,
) : PagingSource<Int, Photo>() {
    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Photo> {
        val page = params.key ?: 1
        return try {
            val response = api.getPhotos(page = page, perPage = pageSize)
            LoadResult.Page(
                data = response.map { it.toDomain() },
                prevKey = null,
                nextKey = if (response.isEmpty()) null else page + 1,
            )
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            LoadResult.Error(AppException(e.toAppError()))
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Photo>): Int? = null
}
