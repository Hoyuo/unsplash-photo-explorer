package me.hoyuo.unsplashphotoexplorer.presentation.components

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import me.hoyuo.unsplashphotoexplorer.domain.model.AppError
import me.hoyuo.unsplashphotoexplorer.presentation.R

@StringRes
private fun AppError.toMessageRes(): Int =
    when (this) {
        AppError.Network -> R.string.error_network
        AppError.Unauthorized -> R.string.error_unauthorized
        AppError.RateLimited -> R.string.error_rate_limited
        AppError.NotFound -> R.string.error_not_found
        is AppError.Unknown -> R.string.error_unknown
    }

@Composable
fun ErrorContent(
    error: AppError,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Text(
            text = stringResource(error.toMessageRes()),
            textAlign = TextAlign.Center,
        )
        Button(
            onClick = onRetry,
            modifier = Modifier.padding(top = 16.dp),
        ) {
            Text(stringResource(R.string.retry))
        }
    }
}
