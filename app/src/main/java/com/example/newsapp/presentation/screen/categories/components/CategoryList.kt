package com.example.newsapp.presentation.screen.categories.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.newsapp.presentation.screen.categories.Category

@Composable
fun CategoryList(
    onCategoryClick: (Category) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        itemsIndexed(Category.getCategoriesList()) { index, item ->
            CategoryCard(
                item = item,
                isOdd = index % 2 == 1,
                onCategoryClick = { onCategoryClick(item) }
            )
        }
    }
}
