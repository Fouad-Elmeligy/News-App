package com.example.newsapp.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.newsapp.presentation.screen.categories.CategoriesScreen
import com.example.newsapp.presentation.screen.news.NewsScreen
import com.example.newsapp.presentation.screen.splash.SplashScreen

@Composable
fun NavGraph() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val route = backStackEntry?.destination?.route

    val categoriesRoute = Destination.Categories::class.qualifiedName
    val newsRoutePrefix = Destination.News::class.qualifiedName ?: ""

    // Title derived reactively from the current destination. This replaces the
    // old pattern of mutating a "screenName" state during composition, which
    // wrote state on every navigation pass.
    val screenTitle = when {
        route == categoriesRoute -> "Home"
        route?.startsWith(newsRoutePrefix) == true ->
            backStackEntry?.toRoute<Destination.News>()?.categoryApiId.orEmpty()
        else -> "" // Splash and unknown destinations: no top bar
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            if (screenTitle.isNotEmpty()) {
                NewsTopAppBar(
                    title = screenTitle,
                    onSearchClick = { /* TODO: open search */ }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            modifier = Modifier.padding(top = innerPadding.calculateTopPadding()),
            navController = navController,
            startDestination = Destination.Splash
        ) {
            composable<Destination.Splash> {
                SplashScreen(
                    onTimeout = {
                        navController.navigate(Destination.Categories) {
                            popUpTo<Destination.Splash> { inclusive = true }
                        }
                    }
                )
            }

            composable<Destination.Categories> {
                CategoriesScreen(
                    onCategoryClick = { categoryApiId ->
                        navController.navigate(Destination.News(categoryApiId = categoryApiId))
                    }
                )
            }

            composable<Destination.News> { entry ->
                val args = entry.toRoute<Destination.News>()
                NewsScreen(categoryApiId = args.categoryApiId)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun NewsTopAppBar(
    title: String,
    onSearchClick: () -> Unit
) {
    CenterAlignedTopAppBar(
        title = {
            Text(text = title, fontWeight = FontWeight.Bold, fontSize = 25.sp)
        },
        actions = {
            IconButton(onClick = onSearchClick) {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = null,
                    modifier = Modifier
                        .padding(end = 10.dp)
                        .size(30.dp)
                )
            }
        },
        colors = TopAppBarColors(
            navigationIconContentColor = MaterialTheme.colorScheme.onBackground,
            containerColor = Color.Transparent,
            titleContentColor = MaterialTheme.colorScheme.onBackground,
            actionIconContentColor = MaterialTheme.colorScheme.onBackground,
            scrolledContainerColor = Color.Transparent
        )
    )
}
