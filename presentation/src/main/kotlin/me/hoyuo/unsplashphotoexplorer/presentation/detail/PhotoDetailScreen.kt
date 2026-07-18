package me.hoyuo.unsplashphotoexplorer.presentation.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import me.hoyuo.unsplashphotoexplorer.domain.model.Photo
import me.hoyuo.unsplashphotoexplorer.presentation.R
import me.hoyuo.unsplashphotoexplorer.presentation.components.ErrorContent
import me.hoyuo.unsplashphotoexplorer.presentation.components.LoadingIndicator
import me.hoyuo.unsplashphotoexplorer.presentation.components.placeholderColor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PhotoDetailScreen(
    onBack: () -> Unit,
    viewModel: PhotoDetailViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val snackBarHostState = remember { SnackbarHostState() }
    val likeErrorMessage = stringResource(R.string.like_error)
    LaunchedEffect(Unit) {
        viewModel.errorEvents.collect { snackBarHostState.showSnackbar(likeErrorMessage) }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.detail_title)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.cd_back))
                    }
                },
            )
        },
        snackbarHost = { SnackbarHost(snackBarHostState) },
    ) { padding ->
        val contentModifier = Modifier.fillMaxSize().padding(padding)
        when (val state = uiState) {
            is PhotoDetailUiState.Loading -> {
                LoadingIndicator(contentModifier)
            }

            is PhotoDetailUiState.Error -> {
                ErrorContent(
                    error = state.error,
                    onRetry = { viewModel.load() },
                    modifier = contentModifier,
                )
            }

            is PhotoDetailUiState.Content -> {
                PhotoDetailContent(
                    photo = state.photo,
                    isLiked = state.isLiked,
                    onToggleLike = { viewModel.onToggleLike() },
                    modifier = contentModifier,
                )
            }
        }
    }
}

@Composable
private fun PhotoDetailContent(
    photo: Photo,
    isLiked: Boolean,
    onToggleLike: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val ratio = photo.width.coerceAtLeast(1).toFloat() / photo.height.coerceAtLeast(1)
    Column(modifier = modifier.verticalScroll(rememberScrollState())) {
        AsyncImage(
            model = photo.urls.regular,
            contentDescription = photo.description ?: stringResource(R.string.cd_photo_by, photo.user.name),
            contentScale = ContentScale.FillWidth,
            modifier =
                Modifier
                    .fillMaxWidth()
                    .aspectRatio(ratio)
                    .background(placeholderColor(photo.color)),
        )
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(photo.user.name, style = MaterialTheme.typography.titleMedium)
                Text(stringResource(R.string.user_handle, photo.user.username), style = MaterialTheme.typography.bodySmall)
            }
            IconButton(onClick = onToggleLike) {
                Icon(
                    imageVector = Icons.Filled.Favorite,
                    contentDescription = if (isLiked) stringResource(R.string.cd_unlike) else stringResource(R.string.cd_like),
                    tint = if (isLiked) Color.Red else MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        photo.description?.let {
            Text(
                text = it,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(start = 16.dp, end = 16.dp, bottom = 16.dp),
            )
        }
    }
}
