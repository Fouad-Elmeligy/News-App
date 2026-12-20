package com.example.data.DataSources.News.Remote

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.data.DataSources.News.NewsRemoteDataSource
import com.example.data.Mapper.News.toEntity
import com.example.data.Mapper.News.toEntityFlow
import com.example.data.Models.News.SourcesResponseModel
import com.example.data.Remote.API.NewsService
import com.example.data.Remote.Paging.NewsPagingSource
import com.example.domain.Entities.News.ArticlesItemEntity
import com.example.domain.Entities.News.SourcesItemEntity
import com.example.domain.Utils.Base.Resource
import com.google.gson.Gson
import kotlinx.coroutines.flow.Flow

class NewsRemoteDataSourceImpl(private val newsService: NewsService) : NewsRemoteDataSource {

    override suspend fun fetchSources(categoryId: String): Resource<List<SourcesItemEntity>> {
        return try {
            val response = newsService.getSources(categoryApiId = categoryId)
            if (response.isSuccessful) {
                val sources = response.body()?.sources?.map { it.toEntity() } ?: emptyList()
                Resource.Success(sources)
            } else {
                val errorBody = response.errorBody()?.string()
                val sourceResponse = Gson().fromJson(errorBody, SourcesResponseModel::class.java)
                Resource.Error(
                    sourceResponse.message ?: "Something went wrong when fetching sources"
                )
            }
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Something went wrong when fetching sources")
        }
    }

    // Removed the datasource-level cache: it duplicated the ViewModel's cachedIn()
    // and leaked a mutable singleton across screens. Pager flows are cold and
    // cheap to build; caching belongs in one place (ViewModel + cachedIn).
    override fun fetchNewsBySource(sourceId: String): Flow<PagingData<ArticlesItemEntity>> {
        return Pager(
            config = PagingConfig(pageSize = 10, enablePlaceholders = false),
            pagingSourceFactory = { NewsPagingSource(sourceId = sourceId, newsService = newsService) }
        ).flow.toEntityFlow()
    }
}
