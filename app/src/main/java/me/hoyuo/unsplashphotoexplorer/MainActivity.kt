package me.hoyuo.unsplashphotoexplorer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import dagger.hilt.android.AndroidEntryPoint
import me.hoyuo.unsplashphotoexplorer.presentation.navigation.UnsplashNavHost
import me.hoyuo.unsplashphotoexplorer.presentation.theme.UnsplashPhotoExplorerTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UnsplashPhotoExplorerTheme {
                UnsplashNavHost()
            }
        }
    }
}
