package com.example.newsapp.presentation.screen.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.example.newsapp.R
import kotlinx.coroutines.delay

private const val SPLASH_DURATION_MS = 2000L

// Splash is now a route inside the single-activity NavGraph instead of a
// dedicated Activity that blocked the main thread with Handler.postDelayed.
@Composable
fun SplashScreen(
    onTimeout: () -> Unit,
    modifier: Modifier = Modifier
) {
    LaunchedEffect(Unit) {
        delay(SPLASH_DURATION_MS)
        onTimeout()
    }

    Image(
        painter = painterResource(
            if (isSystemInDarkTheme()) R.drawable.splash_screen_dark
            else R.drawable.splash_screen_light
        ),
        contentDescription = null,
        contentScale = ContentScale.Crop,
        modifier = modifier.fillMaxSize()
    )
}
