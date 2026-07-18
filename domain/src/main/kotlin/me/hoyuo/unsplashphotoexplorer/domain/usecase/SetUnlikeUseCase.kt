package me.hoyuo.unsplashphotoexplorer.domain.usecase

import dagger.Reusable
import me.hoyuo.unsplashphotoexplorer.domain.repository.LikeRepository
import javax.inject.Inject

@Reusable
class SetUnlikeUseCase
    @Inject
    constructor(
        private val likeRepository: LikeRepository,
    ) {
        suspend operator fun invoke(id: String): Result<Unit> = likeRepository.unlike(id)
    }
