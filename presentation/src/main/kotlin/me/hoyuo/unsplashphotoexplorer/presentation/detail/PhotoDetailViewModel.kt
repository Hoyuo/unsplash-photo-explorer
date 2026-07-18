package me.hoyuo.unsplashphotoexplorer.presentation.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import me.hoyuo.unsplashphotoexplorer.domain.model.Photo
import me.hoyuo.unsplashphotoexplorer.domain.model.asAppError
import me.hoyuo.unsplashphotoexplorer.domain.usecase.GetPhotoItemUseCase
import me.hoyuo.unsplashphotoexplorer.domain.usecase.IsLikedPhotoUseCase
import me.hoyuo.unsplashphotoexplorer.domain.usecase.SetLikedUseCase
import me.hoyuo.unsplashphotoexplorer.domain.usecase.SetUnlikeUseCase
import javax.inject.Inject

@HiltViewModel
class PhotoDetailViewModel
    @Inject
    constructor(
        savedStateHandle: SavedStateHandle,
        private val getPhotoItemUseCase: GetPhotoItemUseCase,
        isLikedPhotoUseCase: IsLikedPhotoUseCase,
        private val setLikedUseCase: SetLikedUseCase,
        private val setUnlikeUseCase: SetUnlikeUseCase,
    ) : ViewModel() {
        private val photoId: String = checkNotNull(savedStateHandle["id"])

        private val photoResult = MutableStateFlow<Result<Photo>?>(null)
        private var loadJob: Job? = null
        private val _errorEvents = MutableSharedFlow<Unit>(extraBufferCapacity = 1)
        val errorEvents: SharedFlow<Unit> = _errorEvents

        val uiState: StateFlow<PhotoDetailUiState> =
            combine(photoResult, isLikedPhotoUseCase(photoId)) { result, isLiked ->
                when (result) {
                    null -> {
                        PhotoDetailUiState.Loading
                    }

                    else -> {
                        result.fold(
                            onSuccess = { PhotoDetailUiState.Content(it, isLiked) },
                            onFailure = { PhotoDetailUiState.Error(it.asAppError()) },
                        )
                    }
                }
            }.stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = PhotoDetailUiState.Loading,
            )

        init {
            load()
        }

        fun load() {
            loadJob?.cancel()
            loadJob =
                viewModelScope.launch {
                    photoResult.value = null
                    photoResult.value = getPhotoItemUseCase(photoId)
                }
        }

        fun onToggleLike() {
            val photo = (uiState.value as? PhotoDetailUiState.Content)?.photo ?: return
            viewModelScope.launch {
                val isLiked = (uiState.value as? PhotoDetailUiState.Content)?.isLiked ?: return@launch

                if (isLiked) {
                    setUnlikeUseCase(photo.id).onFailure { _errorEvents.tryEmit(Unit) }
                } else {
                    setLikedUseCase(photo).onFailure { _errorEvents.tryEmit(Unit) }
                }
            }
        }
    }
