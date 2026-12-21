package com.example.domain.UseCases

import androidx.paging.PagingData
import com.example.domain.Entities.News.ArticlesItemEntity
import com.example.domain.Entities.News.SourcesItemEntity
import com.example.domain.Repositories.News.NewsRepository
import com.example.domain.UseCases.News.GetNewsBySourceUseCase
import com.example.domain.UseCases.News.GetSourcesUseCase
import com.example.domain.Utils.Base.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * Verifies use cases delegate straight to the repository contract.
 * (Fake implementation — no mocking library needed.)
 */
class UseCaseDelegationTest {

    private class FakeRepository(
        private val sourcesResult: Resource<List<SourcesItemEntity>>,
        private val newsResult: Flow<PagingData<ArticlesItemEntity>> = flowOf(PagingData.empty())
    ) : NewsRepository {
        var lastSourcesCategory: String? = null
        var lastNewsSource: String? = null

        override suspend fun getSources(categoryId: String): Resource<List<SourcesItemEntity>> {
            lastSourcesCategory = categoryId
            return sourcesResult
        }

        override fun getNewsBySource(sourceId: String): Flow<PagingData<ArticlesItemEntity>> {
            lastNewsSource = sourceId
            return newsResult
        }
    }

    @Test
    fun `GetSourcesUseCase passes categoryId to repository and returns its result`() {
        val success = Resource.Success(listOf(SourcesItemEntity(id = "bbc", name = "BBC")))
        val repo = FakeRepository(success)
        val result = GetSourcesUseCase(repo)("technology")
        assertEquals("technology", repo.lastSourcesCategory)
        assertEquals(success, result)
    }

    @Test
    fun `GetSourcesUseCase propagates Error resource`() {
        val error = Resource.Error<List<SourcesItemEntity>>("offline")
        val repo = FakeRepository(error)
        val result = GetSourcesUseCase(repo)("business")
        assertEquals("offline", (result as Resource.Error).errorMessage)
    }

    @Test
    fun `GetNewsBySourceUseCase passes sourceId to repository`() {
        val repo = FakeRepository(Resource.Error("no"))
        GetNewsBySourceUseCase(repo)("bbc-news").first()
        assertEquals("bbc-news", repo.lastNewsSource)
    }
}
