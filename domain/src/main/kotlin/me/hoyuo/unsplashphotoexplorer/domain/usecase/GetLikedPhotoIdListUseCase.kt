package me.hoyuo.unsplashphotoexplorer.domain.usecase

import dagger.Reusable
import kotlinx.coroutines.flow.Flow
import me.hoyuo.unsplashphotoexplorer.domain.repository.LikeRepository
import javax.inject.Inject

@Reusable
class GetLikedPhotoIdListUseCase
    @Inject
    constructor(
        private val likeRepository: LikeRepository,
    ) {
        operator fun invoke(): Flow<Set<String>> = likeRepository.getLikedIds()
    }
