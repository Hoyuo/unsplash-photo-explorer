package me.hoyuo.unsplashphotoexplorer.domain.usecase

import androidx.paging.PagingData
import dagger.Reusable
import kotlinx.coroutines.flow.Flow
import me.hoyuo.unsplashphotoexplorer.domain.model.Photo
import me.hoyuo.unsplashphotoexplorer.domain.repository.PhotoRepository
import javax.inject.Inject

@Reusable
class GetPhotoListUseCase
    @Inject
    constructor(
        private val photoRepository: PhotoRepository,
    ) {
        operator fun invoke(): Flow<PagingData<Photo>> = photoRepository.getPhotos()
    }
