package me.hoyuo.unsplashphotoexplorer.domain.usecase

import dagger.Reusable
import me.hoyuo.unsplashphotoexplorer.domain.model.Photo
import me.hoyuo.unsplashphotoexplorer.domain.repository.PhotoRepository
import javax.inject.Inject

@Reusable
class GetPhotoItemUseCase
    @Inject
    constructor(
        private val photoRepository: PhotoRepository,
    ) {
        suspend operator fun invoke(id: String): Result<Photo> = photoRepository.getPhoto(id)
    }
