package me.hoyuo.unsplashphotoexplorer.presentation.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import me.hoyuo.unsplashphotoexplorer.domain.model.Photo
import me.hoyuo.unsplashphotoexplorer.domain.usecase.GetLikedPhotoIdListUseCase
import me.hoyuo.unsplashphotoexplorer.domain.usecase.GetPhotoListUseCase
import me.hoyuo.unsplashphotoexplorer.domain.usecase.SetLikedUseCase
import me.hoyuo.unsplashphotoexplorer.domain.usecase.SetUnlikeUseCase
import javax.inject.Inject

@HiltViewModel
class PhotoListViewModel
    @Inject
    constructor(
        getPhotoListUseCase: GetPhotoListUseCase,
        getLikedPhotoIdListUseCase: GetLikedPhotoIdListUseCase,
        private val setLikedUseCase: SetLikedUseCase,
        private val setUnlikeUseCase: SetUnlikeUseCase,
    ) : ViewModel() {
        val photos: Flow<PagingData<Photo>> =
            getPhotoListUseCase().cachedIn(viewModelScope)

        val likedIds: StateFlow<Set<String>> =
            getLikedPhotoIdListUseCase()
                .stateIn(
                    scope = viewModelScope,
                    started = SharingStarted.WhileSubscribed(5_000),
                    initialValue = emptySet(),
                )
        private val _errorEvents = MutableSharedFlow<Unit>(extraBufferCapacity = 1)
        val errorEvents: SharedFlow<Unit> = _errorEvents

        fun onToggleLike(photo: Photo) {
            viewModelScope.launch {
                if (likedIds.value.contains(photo.id)) {
                    setUnlikeUseCase(photo.id).onFailure { _errorEvents.tryEmit(Unit) }
                } else {
                    setLikedUseCase(photo).onFailure { _errorEvents.tryEmit(Unit) }
                }
            }
        }
    }
