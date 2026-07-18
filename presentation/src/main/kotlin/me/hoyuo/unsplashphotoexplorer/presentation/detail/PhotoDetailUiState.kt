package me.hoyuo.unsplashphotoexplorer.presentation.detail

import me.hoyuo.unsplashphotoexplorer.domain.model.AppError
import me.hoyuo.unsplashphotoexplorer.domain.model.Photo

sealed interface PhotoDetailUiState {
    data object Loading : PhotoDetailUiState

    data class Content(
        val photo: Photo,
        val isLiked: Boolean,
    ) : PhotoDetailUiState

    data class Error(
        val error: AppError,
    ) : PhotoDetailUiState
}
