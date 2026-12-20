package com.example.data.DataSources.News

import androidx.paging.PagingData
import com.example.domain.Entities.News.ArticlesItemEntity
import com.example.domain.Entities.News.SourcesItemEntity
import com.example.domain.Utils.Base.Resource
import kotlinx.coroutines.flow.Flow

// Contracts for how the data layer talks to Room and the network.
// These belong to the data layer (moved out of domain.Repositories.News),
// so Domain only exposes NewsRepository.
interface NewsLocalDataSource {
    suspend fun getSources(categoryId: String): Resource<List<SourcesItemEntity>>
    suspend fun saveSources(source: List<SourcesItemEntity>): Resource<Unit>
}

interface NewsRemoteDataSource {
    suspend fun fetchSources(categoryId: String): Resource<List<SourcesItemEntity>>

    // Not suspend: returns a cold Pager flow; caching is owned by the ViewModel via cachedIn.
    fun fetchNewsBySource(sourceId: String): Flow<PagingData<ArticlesItemEntity>>
}
