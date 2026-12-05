package com.example.newsapi.common.mapper;

import com.example.newsapi.common.resquest.NewsRequest;
import com.example.newsapi.common.response.NewsResponse;
import com.example.newsapi.features.news.News;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface NewsMapper {
    News toNews(NewsRequest newsRequest);
    NewsResponse toNewsResponse(News news);
    void updateNews(@MappingTarget News news, NewsRequest newsRequest);
}
