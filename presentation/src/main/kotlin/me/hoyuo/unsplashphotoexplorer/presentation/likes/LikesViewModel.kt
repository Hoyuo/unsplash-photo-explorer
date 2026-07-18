package me.hoyuo.unsplashphotoexplorer.presentation.likes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.launch
import me.hoyuo.unsplashphotoexplorer.domain.model.LikedPhoto
import me.hoyuo.unsplashphotoexplorer.domain.usecase.GetLikedPhotoListUseCase
import me.hoyuo.unsplashphotoexplorer.domain.usecase.SetUnlikeUseCase
import javax.inject.Inject

@HiltViewModel
class LikesViewModel
    @Inject
    constructor(
        getLikedPhotoListUseCase: GetLikedPhotoListUseCase,
        private val setUnlikeUseCase: SetUnlikeUseCase,
    ) : ViewModel() {
        val likedPhotos: Flow<PagingData<LikedPhoto>> =
            getLikedPhotoListUseCase()
                .cachedIn(viewModelScope)

        private val _errorEvents = MutableSharedFlow<Unit>(extraBufferCapacity = 1)
        val errorEvents: SharedFlow<Unit> = _errorEvents

        fun onUnlike(id: String) {
            viewModelScope.launch {
                setUnlikeUseCase(id).onFailure { _errorEvents.tryEmit(Unit) }
            }
        }
    }
