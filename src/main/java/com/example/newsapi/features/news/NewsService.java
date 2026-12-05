package com.example.newsapi.features.news;

import com.example.newsapi.common.exception.AppException;
import com.example.newsapi.common.exception.ErrorCode;
import com.example.newsapi.common.mapper.NewsMapper;
import com.example.newsapi.common.resquest.NewsRequest;
import com.example.newsapi.common.response.NewsResponse;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class NewsService {
    NewsRepository newsRepository;
    NewsMapper newsMapper;

    public NewsResponse createNews(NewsRequest request) {
        News news = newsMapper.toNews(request);
        if (news.getStatus() == null) news.setStatus("DRAFT");
        return newsMapper.toNewsResponse(newsRepository.save(news));
    }

    public Page<NewsResponse> getPublicNews(String keyword, String category,
                                             int page, int size, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return newsRepository.searchNews(keyword, category, "PUBLISHED", pageable)
                .map(newsMapper::toNewsResponse);
    }

    public Page<NewsResponse> getAllNews(String keyword, String category, String status,
                                         int page, int size, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return newsRepository.searchNews(keyword, category, status, pageable)
                .map(newsMapper::toNewsResponse);
    }

    public NewsResponse getNewsById(String id) {
        News news = newsRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.NEWS_NOT_FOUND));
        return newsMapper.toNewsResponse(news);
    }

    public NewsResponse updateNews(String id, NewsRequest request) {
        News news = newsRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.NEWS_NOT_FOUND));
        newsMapper.updateNews(news, request);
        return newsMapper.toNewsResponse(newsRepository.save(news));
    }

    public void deleteNews(String id) {
        if (!newsRepository.existsById(id)) {
            throw new AppException(ErrorCode.NEWS_NOT_FOUND);
        }
        newsRepository.deleteById(id);
    }
}
