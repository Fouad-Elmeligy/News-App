package com.example.newsapp.presentation.screen.categories.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.newsapp.R
import com.example.newsapp.ui.theme.ViewAllButtonBgColor

// One button instead of the duplicated Even/Odd variants — only the icon
// side differs, handled by iconAtEnd.
@Composable
fun ViewAllButton(
    iconAtEnd: Boolean,
    text: String = "View All  ",
    modifier: Modifier = Modifier
) {
    Button(
        onClick = {},
        colors = ButtonColors(
            containerColor = ViewAllButtonBgColor,
            contentColor = MaterialTheme.colorScheme.onBackground,
            disabledContentColor = Color.Transparent,
            disabledContainerColor = Color.Transparent
        ),
        modifier = modifier
            .width(150.dp)
            .height(50.dp),
        contentPadding = PaddingValues(0.dp)
    ) {
        if (iconAtEnd) {
            Text(
                text = text,
                fontSize = 20.sp,
                modifier = Modifier.padding(start = 20.dp)
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                CircleIconButton(iconRes = R.drawable.caret_right)
            }
        } else {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                CircleIconButton(iconRes = R.drawable.caret_left)
                Text(text = text, fontSize = 20.sp)
            }
        }
    }
}

@Composable
private fun CircleIconButton(iconRes: Int) {
    IconButton(
        onClick = {},
        modifier = Modifier.background(
            color = MaterialTheme.colorScheme.background,
            shape = CircleShape
        )
    ) {
        Icon(
            painter = painterResource(iconRes),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.size(20.dp)
        )
    }
}
