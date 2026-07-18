package me.hoyuo.unsplashphotoexplorer.presentation.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import me.hoyuo.unsplashphotoexplorer.domain.model.Photo
import me.hoyuo.unsplashphotoexplorer.domain.model.asAppError
import me.hoyuo.unsplashphotoexplorer.domain.usecase.GetPhotoItemUseCase
import javax.inject.Inject

@HiltViewModel
class PhotoDetailViewModel
    @Inject
    constructor(
        savedStateHandle: SavedStateHandle,
        private val getPhotoItemUseCase: GetPhotoItemUseCase,
    ) : ViewModel() {
        private val photoId: String = checkNotNull(savedStateHandle["id"])

        private val photoResult = MutableStateFlow<Result<Photo>?>(null)
        private var loadJob: Job? = null

        val uiState: StateFlow<PhotoDetailUiState> =
            photoResult
                .map {
                    when (it) {
                        null -> {
                            PhotoDetailUiState.Loading
                        }

                        else -> {
                            it.fold(
                                onSuccess = { PhotoDetailUiState.Content(it) },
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
    }
