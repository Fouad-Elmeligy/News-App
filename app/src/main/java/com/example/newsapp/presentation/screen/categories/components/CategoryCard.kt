package com.example.newsapp.presentation.screen.categories.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.newsapp.presentation.screen.categories.Category

// One card instead of the duplicated IsEvenIndex/IsOddIndex composables —
// the two layouts only differ in image position, handled by isOdd.
@Composable
fun CategoryCard(
    item: Category,
    isOdd: Boolean,
    onCategoryClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(200.dp),
        shape = RoundedCornerShape(13.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.onBackground
        ),
        onClick = onCategoryClick
    ) {
        if (!isOdd) {
            Row {
                Image(
                    painter = painterResource(item.imageRes),
                    contentDescription = null,
                    modifier = Modifier.fillMaxWidth(0.5f),
                    contentScale = ContentScale.FillBounds
                )
                Spacer(modifier = Modifier.fillMaxWidth(0.05f))
                Column(
                    horizontalAlignment = Alignment.Start,
                    verticalArrangement = Arrangement.SpaceAround,
                    modifier = Modifier
                        .fillMaxHeight()
                        .fillMaxWidth()
                ) {
                    Text(
                        text = stringResource(item.titleRes),
                        color = MaterialTheme.colorScheme.background,
                        fontSize = 27.sp
                    )
                    ViewAllButton(iconAtEnd = true)
                }
            }
        } else {
            Row(horizontalArrangement = Arrangement.End) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceAround,
                    modifier = Modifier
                        .fillMaxHeight()
                        .fillMaxWidth(0.5f)
                ) {
                    Text(
                        text = stringResource(item.titleRes),
                        color = MaterialTheme.colorScheme.background,
                        fontSize = 30.sp
                    )
                    ViewAllButton(iconAtEnd = false)
                }
                Image(
                    painter = painterResource(item.imageRes),
                    contentDescription = null,
                    modifier = Modifier.fillMaxWidth(),
                    contentScale = ContentScale.FillBounds
                )
            }
        }
    }
}
