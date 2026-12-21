package com.example.newsapp.presentation.screen.news.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.newsapp.R
import androidx.compose.ui.unit.sp
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.newsapp.presentation.screen.news.NewsViewModel

@Composable
fun NewsList(
    sourceId: String,
    viewModel: NewsViewModel
) {
    // NewsScreen guarantees sourceId is not blank; getPagedNews reuses one
    // cached flow per source, so LazyPagingItems stays stable across recompositions.
    val context = LocalContext.current
    val genericError = stringResource(R.string.error_generic)
    val newsList = viewModel.getPagedNews(sourceId).collectAsLazyPagingItems()
    // Handle refresh AND initial-load errors; previously append errors were
    // silently ignored, leaving the user stuck with no feedback.
    val loadState = newsList.loadState.refresh.takeIf { it is LoadState.Error }
        ?: newsList.loadState.append.takeIf { it is LoadState.Error }
        ?: newsList.loadState.initial

    when (loadState) {
        is LoadState.Loading -> Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CircularProgressIndicator(color = Color.Cyan, strokeWidth = 10.dp)
            Text(
                text = "Loading News....",
                color = MaterialTheme.colorScheme.onBackground,
                fontSize = 18.sp,
                modifier = Modifier.padding(top = 16.dp)
            )
        }

        is LoadState.Error -> Text(
            text = context.getString(R.string.error_news_load, loadState.error.message ?: genericError),
            color = MaterialTheme.colorScheme.onBackground,
            fontSize = 25.sp
        )

        else -> {
            if (newsList.itemCount == 0) {
                Text(
                    text = "No news available",
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    color = MaterialTheme.colorScheme.onBackground
                )
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(top = 5.dp)
                ) {
                    items(count = newsList.itemCount) { index ->
                        newsList[index]?.let { article ->
                            NewsCard(articlesItem = article)
                        }
                    }
                }
            }
        }
    }
}
