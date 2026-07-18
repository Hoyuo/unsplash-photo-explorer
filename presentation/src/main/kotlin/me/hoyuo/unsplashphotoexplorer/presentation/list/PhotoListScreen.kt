package me.hoyuo.unsplashphotoexplorer.presentation.list

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.itemKey
import me.hoyuo.unsplashphotoexplorer.domain.model.asAppError
import me.hoyuo.unsplashphotoexplorer.presentation.R
import me.hoyuo.unsplashphotoexplorer.presentation.components.ErrorContent
import me.hoyuo.unsplashphotoexplorer.presentation.components.LoadingIndicator
import me.hoyuo.unsplashphotoexplorer.presentation.components.PhotoCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PhotoListScreen(
    onPhotoClick: (String) -> Unit,
    onLikesClick: () -> Unit,
    viewModel: PhotoListViewModel = hiltViewModel(),
) {
    val photos = viewModel.photos.collectAsLazyPagingItems()

    var isRefreshing by remember { mutableStateOf(false) }
    val refresh = photos.loadState.refresh
    LaunchedEffect(refresh) {
        if (isRefreshing && refresh !is LoadState.Loading) {
            isRefreshing = false
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.list_title)) },
                actions = {
                    IconButton(onClick = onLikesClick) {
                        Icon(
                            Icons.Outlined.FavoriteBorder,
                            contentDescription = stringResource(R.string.cd_liked_photos),
                            tint = Color.Red,
                        )
                    }
                },
            )
        },
    ) { padding ->
        PullToRefreshBox(
            isRefreshing = isRefreshing,
            onRefresh = {
                isRefreshing = true
                photos.refresh()
            },
            modifier =
                Modifier
                    .fillMaxSize()
                    .padding(padding),
        ) {
            when (refresh) {
                is LoadState.Loading if photos.itemCount == 0 -> {
                    LoadingIndicator(Modifier.fillMaxSize())
                }

                is LoadState.Error if photos.itemCount == 0 -> {
                    ErrorContent(
                        error = refresh.error.asAppError(),
                        onRetry = { photos.retry() },
                    )
                }

                else -> {
                    LazyVerticalStaggeredGrid(
                        columns = StaggeredGridCells.Fixed(2),
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(8.dp),
                        verticalItemSpacing = 8.dp,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        items(
                            count = photos.itemCount,
                            key = photos.itemKey { it.id },
                        ) { index ->
                            photos[index]?.let { photo ->
                                PhotoCard(
                                    photo = photo,
                                    onClick = { onPhotoClick(photo.id) },
                                )
                            }
                        }
                        when (photos.loadState.append) {
                            is LoadState.Loading -> {
                                item(span = StaggeredGridItemSpan.FullLine) {
                                    LoadingIndicator(
                                        Modifier
                                            .fillMaxWidth()
                                            .padding(16.dp),
                                    )
                                }
                            }

                            is LoadState.Error -> {
                                item(span = StaggeredGridItemSpan.FullLine) {
                                    TextButton(
                                        onClick = { photos.retry() },
                                        modifier =
                                            Modifier
                                                .fillMaxWidth()
                                                .padding(16.dp),
                                    ) { Text(stringResource(R.string.list_load_more_retry)) }
                                }
                            }

                            else -> {
                                Unit
                            }
                        }
                    }
                }
            }
        }
    }
}
