package com.example.newsapp.presentation.screen.news

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.domain.Entities.News.ArticlesItemEntity
import com.example.domain.Entities.News.SourcesItemEntity
import com.example.domain.UseCases.News.GetNewsBySourceUseCase
import com.example.domain.UseCases.News.GetSourcesUseCase
import com.example.domain.Utils.Base.Resource
import com.example.newsapp.R
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class NewsViewModel(
    private val getNewsBySourceUseCase: GetNewsBySourceUseCase,
    private val getSourcesUseCase: GetSourcesUseCase,
    private val application: Application
) : ViewModel() {

    private val _sourcesResource =
        MutableStateFlow<Resource<List<SourcesItemEntity>>>(Resource.Initial())
    val sourcesResource: StateFlow<Resource<List<SourcesItemEntity>>> =
        _sourcesResource.asStateFlow()

    private var currentSourceId: String? = null
    private var currentNewsFlow: Flow<PagingData<ArticlesItemEntity>>? = null

    // Fixed: previously this launched a coroutine and returned
    // currentNewsArticlesFlow!! before the coroutine had assigned it, so the
    // first call could throw. The use case no longer suspends, so the cached
    // flow is created synchronously and reused for the same source.
    fun getPagedNews(sourceId: String): Flow<PagingData<ArticlesItemEntity>> {
        currentNewsFlow?.takeIf { currentSourceId == sourceId }?.let { return it }
        val newFlow = getNewsBySourceUseCase(sourceId).cachedIn(viewModelScope)
        currentSourceId = sourceId
        currentNewsFlow = newFlow
        return newFlow
    }

    fun getSources(categoryApiId: String) {
        viewModelScope.launch(Dispatchers.IO) {
            _sourcesResource.value = Resource.Loading()
            try {
                _sourcesResource.value = getSourcesUseCase(categoryApiId)
            } catch (e: Exception) {
                _sourcesResource.value = Resource.Error(
                    e.message ?: application.getString(R.string.error_unknown)
                )
            }
        }
    }
}
