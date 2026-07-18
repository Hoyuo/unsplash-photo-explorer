package me.hoyuo.unsplashphotoexplorer.presentation.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import me.hoyuo.unsplashphotoexplorer.domain.model.Photo
import me.hoyuo.unsplashphotoexplorer.domain.usecase.GetPhotoListUseCase
import javax.inject.Inject

@HiltViewModel
class PhotoListViewModel
    @Inject
    constructor(
        getPagedPhotosUseCase: GetPhotoListUseCase,
    ) : ViewModel() {
        val photos: Flow<PagingData<Photo>> =
            getPagedPhotosUseCase().cachedIn(viewModelScope)
    }
