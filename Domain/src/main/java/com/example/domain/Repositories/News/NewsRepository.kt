package com.example.domain.Repositories.News

import androidx.paging.PagingData
import com.example.domain.Entities.News.ArticlesItemEntity
import com.example.domain.Entities.News.SourcesItemEntity
import com.example.domain.Utils.Base.Resource
import kotlinx.coroutines.flow.Flow

interface NewsRepository {
    suspend fun getSources(categoryId: String): Resource<List<SourcesItemEntity>>

    // Not suspend: building the Pager flow needs no suspension. Callers
    // wrap it in cachedIn() and share one stable Flow per source.
    fun getNewsBySource(sourceId: String): Flow<PagingData<ArticlesItemEntity>>
}
