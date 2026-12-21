package com.example.data.Remote.Paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.data.Models.News.ArticlesItemModel
import com.example.data.Remote.API.NewsService

class NewsPagingSource(
    private val newsService: NewsService,
    val sourceId: String
) : PagingSource<Int, ArticlesItemModel>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, ArticlesItemModel> {
        return try {
            val currentPage = params.key ?: 1
            val response = newsService.getNewsBySource(
                sourcesId = sourceId,
                page = currentPage
            )
            // NewsAPI returns HTTP 200 with status="error" for bad keys/quota.
            // Without this check the UI silently showed "No news available".
            if (response.status.equals("error", ignoreCase = true)) {
                return LoadResult.Error(
                    Exception(response.message ?: "News API returned an error")
                )
            }
            val articles = response.articles ?: emptyList()
            val prevKey = if (currentPage == 1) null else currentPage - 1
            val nextKey = if (articles.isEmpty()) null else currentPage + 1

            LoadResult.Page(data = articles, prevKey = prevKey, nextKey = nextKey)
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, ArticlesItemModel>): Int? {
        return state.anchorPosition?.let { position ->
            val anchorPage = state.closestPageToPosition(position)
            anchorPage?.prevKey?.plus(1) ?: anchorPage?.nextKey?.minus(1)
        }
    }
}
