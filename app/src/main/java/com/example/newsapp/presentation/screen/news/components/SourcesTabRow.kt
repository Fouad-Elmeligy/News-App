package com.example.newsapp.presentation.screen.news.components

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.domain.Entities.News.SourcesItemEntity
import com.example.domain.Utils.Base.Resource
import com.example.newsapp.presentation.screen.news.NewsViewModel

@Composable
fun SourcesTabRow(
    categoryApiId: String,
    viewModel: NewsViewModel,
    onSourceClick: (String) -> Unit
) {
    var selectedIndex by remember { mutableIntStateOf(0) }
    var isInitialized by remember { mutableStateOf(false) }
    val sourceState by viewModel.sourcesResource.collectAsState()
    val context = LocalContext.current

    LaunchedEffect(categoryApiId) {
        viewModel.getSources(categoryApiId)
    }

    // Auto-select the first source once. Previously every state emission
    // (loading -> success) re-fired this effect.
    LaunchedEffect(sourceState) {
        val current = sourceState
        if (current is Resource.Success<*> && !isInitialized) {
            val sources = (current as Resource.Success<List<SourcesItemEntity>>).data
            if (sources.isNotEmpty()) {
                onSourceClick(sources[0].id)
                isInitialized = true
            }
        }
    }

    when (val state = sourceState) {
        is Resource.Initial -> {}

        is Resource.Loading -> {
            CircularProgressIndicator(color = Color.Cyan, strokeWidth = 10.dp)
        }

        is Resource.Error -> {
            LaunchedEffect(state.errorMessage) {
                Toast.makeText(context, state.errorMessage, Toast.LENGTH_SHORT).show()
            }
        }

        is Resource.Success -> {
            val sources = (state as Resource.Success<List<SourcesItemEntity>>).data
            if (sources.isEmpty()) {
                Text(text = "No sources", color = Color.Red)
            } else {
                LazyRow {
                    itemsIndexed(sources) { index, item ->
                        SourcesItem(
                            sourcesItem = item,
                            index = index,
                            selectedIndex = selectedIndex
                        ) { clickedIndex, sourcesItem ->
                            selectedIndex = clickedIndex
                            onSourceClick(sourcesItem.id)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SourcesItem(
    sourcesItem: SourcesItemEntity,
    index: Int,
    selectedIndex: Int,
    onSourceClickListener: (Int, SourcesItemEntity) -> Unit
) {
    val isSelected = index == selectedIndex
    Text(
        text = sourcesItem.name ?: "",
        fontWeight = if (isSelected) FontWeight.W900 else FontWeight.W500,
        color = if (isSelected) Color.Cyan else Color.Unspecified,
        textDecoration = if (isSelected) TextDecoration.Underline else TextDecoration.None,
        modifier = Modifier
            .clickable { onSourceClickListener(index, sourcesItem) }
            .padding(horizontal = 5.dp)
    )
}
