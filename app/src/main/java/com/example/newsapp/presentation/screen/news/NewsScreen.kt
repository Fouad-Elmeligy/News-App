package com.example.newsapp.presentation.screen.news

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.newsapp.presentation.screen.news.components.NewsList
import com.example.newsapp.presentation.screen.news.components.SourcesTabRow
import org.koin.androidx.compose.koinViewModel

@Composable
fun NewsScreen(
    categoryApiId: String,
    modifier: Modifier = Modifier
) {
    val viewModel: NewsViewModel = koinViewModel()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        var sourceId by remember { mutableStateOf("") }

        SourcesTabRow(
            categoryApiId = categoryApiId,
            viewModel = viewModel,
            onSourceClick = { sourceId = it }
        )

        Spacer(modifier = Modifier.padding(top = 15.dp))

        if (sourceId.isNotBlank()) {
            NewsList(sourceId = sourceId, viewModel = viewModel)
        }
    }
}
