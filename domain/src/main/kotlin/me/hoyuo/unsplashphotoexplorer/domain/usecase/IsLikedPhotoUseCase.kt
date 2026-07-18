package me.hoyuo.unsplashphotoexplorer.domain.usecase

import dagger.Reusable
import kotlinx.coroutines.flow.Flow
import me.hoyuo.unsplashphotoexplorer.domain.repository.LikeRepository
import javax.inject.Inject

@Reusable
class IsLikedPhotoUseCase
    @Inject
    constructor(
        private val likeRepository: LikeRepository,
    ) {
        operator fun invoke(id: String): Flow<Boolean> = likeRepository.isLiked(id)
    }
