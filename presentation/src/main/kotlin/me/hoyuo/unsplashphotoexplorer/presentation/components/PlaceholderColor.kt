package me.hoyuo.unsplashphotoexplorer.presentation.components

import androidx.compose.ui.graphics.Color
import androidx.core.graphics.toColorInt

internal fun placeholderColor(hex: String?): Color =
    hex
        ?.let { runCatching { Color(it.toColorInt()) }.getOrNull() }
        ?: Color.LightGray
