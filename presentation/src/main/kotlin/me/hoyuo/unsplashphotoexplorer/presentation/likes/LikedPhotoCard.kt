package me.hoyuo.unsplashphotoexplorer.presentation.likes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import me.hoyuo.unsplashphotoexplorer.domain.model.LikedPhoto
import me.hoyuo.unsplashphotoexplorer.presentation.R
import me.hoyuo.unsplashphotoexplorer.presentation.components.placeholderColor
import java.io.File

@Composable
fun LikedPhotoCard(
    likedPhoto: LikedPhoto,
    onUnlike: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val ratio = likedPhoto.width.coerceAtLeast(1).toFloat() / likedPhoto.height.coerceAtLeast(1)
    Box(
        modifier =
            modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp)),
    ) {
        AsyncImage(
            model = File(likedPhoto.localImagePath),
            contentDescription = likedPhoto.description ?: stringResource(R.string.cd_photo_by, likedPhoto.userName),
            contentScale = ContentScale.Crop,
            modifier =
                Modifier
                    .fillMaxWidth()
                    .aspectRatio(ratio)
                    .background(placeholderColor(likedPhoto.color)),
        )
        IconButton(
            onClick = onUnlike,
            modifier = Modifier.align(Alignment.TopEnd),
        ) {
            Icon(
                imageVector = Icons.Filled.Favorite,
                contentDescription = stringResource(R.string.cd_unlike),
                tint = Color.Red,
            )
        }
        Text(
            text = likedPhoto.userName,
            color = Color.White,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier =
                Modifier
                    .align(Alignment.BottomStart)
                    .padding(8.dp),
        )
    }
}
