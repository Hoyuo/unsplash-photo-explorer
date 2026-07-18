package me.hoyuo.unsplashphotoexplorer.domain.usecase

import androidx.paging.PagingData
import dagger.Reusable
import kotlinx.coroutines.flow.Flow
import me.hoyuo.unsplashphotoexplorer.domain.model.LikedPhoto
import me.hoyuo.unsplashphotoexplorer.domain.repository.LikeRepository
import javax.inject.Inject

@Reusable
class GetLikedPhotoListUseCase
    @Inject
    constructor(
        private val likeRepository: LikeRepository,
    ) {
        operator fun invoke(): Flow<PagingData<LikedPhoto>> = likeRepository.getLikedPhotoList()
    }
