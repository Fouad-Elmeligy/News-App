package com.example.data.Mapper.News
import androidx.paging.map
import kotlinx.coroutines.flow.map
import androidx.paging.PagingData
import com.example.data.Models.News.ArticlesItemModel
import com.example.data.Models.News.SourcesItemModel
import com.example.domain.Entities.News.ArticlesItemEntity
import com.example.domain.Entities.News.SourcesItemEntity
import kotlinx.coroutines.flow.Flow


// Always use named arguments here — positional args previously mapped
// `country` into `category`, which silently broke the offline cache query.
fun SourcesItemModel.toEntity() = SourcesItemEntity(
    country = country,
    name = name,
    description = description,
    language = language,
    id = id,
    category = category,
    url = url
)

fun ArticlesItemModel.toEntity() = ArticlesItemEntity(
    publishedAt = publishedAt,
    author = author,
    urlToImage = urlToImage,
    description = description,
    title = title,
    url = url,
    content = content
)

fun SourcesItemEntity.toModel() = SourcesItemModel(
    country = country,
    name = name,
    description = description,
    language = language,
    id = id,
    category = category,
    url = url
)

fun Flow<PagingData<ArticlesItemModel>>.toEntityFlow(): Flow<PagingData<ArticlesItemEntity>> {
    return this.map { pagingData ->
        pagingData.map { articleModel ->
            articleModel.toEntity()
        }
    }
}
