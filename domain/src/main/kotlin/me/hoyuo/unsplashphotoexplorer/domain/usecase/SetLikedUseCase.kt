package me.hoyuo.unsplashphotoexplorer.domain.usecase

import dagger.Reusable
import me.hoyuo.unsplashphotoexplorer.domain.model.Photo
import me.hoyuo.unsplashphotoexplorer.domain.repository.LikeRepository
import javax.inject.Inject

@Reusable
class SetLikedUseCase
    @Inject
    constructor(
        private val likeRepository: LikeRepository,
    ) {
        suspend operator fun invoke(photo: Photo): Result<Unit> = likeRepository.like(photo)
    }
