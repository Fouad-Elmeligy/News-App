package com.example.newsapp.presentation.screen.news.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.example.domain.Entities.News.ArticlesItemEntity
import com.example.newsapp.ui.theme.gray

// Fixed: the bottom sheet previously kept state in BOTH NewsCard and
// NewsBottomSheet, so dismissing it internally never reset the outer state
// and the sheet could not be reopened. Single source of truth, hoisted here.
@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun NewsCard(
    articlesItem: ArticlesItemEntity,
    modifier: Modifier = Modifier
) {
    var showBottomSheet by remember { mutableStateOf(false) }

    if (showBottomSheet) {
        NewsBottomSheet(
            articlesItem = articlesItem,
            onDismiss = { showBottomSheet = false }
        )
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 10.dp)
            .border(1.dp, MaterialTheme.colorScheme.onBackground, RoundedCornerShape(16.dp)),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.background),
        onClick = { showBottomSheet = true }
    ) {
        GlideImage(
            articlesItem.urlToImage ?: "",
            contentDescription = null,
            modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth()
                .fillMaxHeight(0.5f)
        )
        Text(
            text = articlesItem.title ?: "",
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.padding(horizontal = 8.dp)
        )
        Row(
            modifier = Modifier
                .padding(top = 5.dp, start = 8.dp, end = 8.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = articlesItem.author ?: "",
                fontSize = 14.sp,
                color = gray,
                modifier = Modifier.fillMaxWidth(0.5f)
            )
            Spacer(modifier = Modifier.padding(horizontal = 5.dp))
            Text(
                text = articlesItem.publishedAt ?: "",
                fontSize = 14.sp,
                color = gray,
                modifier = Modifier.fillMaxWidth(0.5f)
            )
        }
    }
}
