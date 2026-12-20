package com.example.newsapp.presentation.screen.categories

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.example.newsapp.R

data class Category(
    @StringRes val titleRes: Int,
    @DrawableRes val imageRes: Int,
    val apiId: String
) {
    companion object {
        fun getCategoriesList(): List<Category> = listOf(
            Category(titleRes = R.string.general, imageRes = R.drawable.general, apiId = "general"),
            Category(titleRes = R.string.business, imageRes = R.drawable.business, apiId = "business"),
            Category(titleRes = R.string.sports, imageRes = R.drawable.sports, apiId = "sports"),
            Category(titleRes = R.string.technology, imageRes = R.drawable.technology, apiId = "technology"),
            Category(titleRes = R.string.entertainment, imageRes = R.drawable.entertainment, apiId = "entertainment"),
            Category(titleRes = R.string.science, imageRes = R.drawable.scinece, apiId = "science"),
            Category(titleRes = R.string.medicine, imageRes = R.drawable.medicine, apiId = "health")
        )
    }
}
