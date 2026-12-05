package com.example.newsapi.features.news;

import com.example.newsapi.common.response.ApiResponse;
import com.example.newsapi.common.response.NewsResponse;
import com.example.newsapi.common.resquest.NewsRequest;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class NewsController {
    NewsService newsService;

    // ===== PUBLIC APIs =====
    @GetMapping("/public/news")
    public ApiResponse<Page<NewsResponse>> getPublicNews(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String category,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {
        return ApiResponse.<Page<NewsResponse>>builder()
                .message("Get news successfully")
                .result(newsService.getPublicNews(keyword, category, page, size, sortBy, sortDir))
                .build();
    }

    @GetMapping("/public/news/{id}")
    public ApiResponse<NewsResponse> getPublicNewsById(@PathVariable String id) {
        return ApiResponse.<NewsResponse>builder()
                .message("Get news successfully")
                .result(newsService.getNewsById(id))
                .build();
    }

    // ===== PRIVATE APIs (requires auth) =====
    @PostMapping("/admin/news")
    public ApiResponse<NewsResponse> createNews(@RequestBody @Valid NewsRequest request) {
        return ApiResponse.<NewsResponse>builder()
                .message("News created successfully")
                .result(newsService.createNews(request))
                .build();
    }

    @GetMapping("/admin/news")
    public ApiResponse<Page<NewsResponse>> getAllNews(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {
        return ApiResponse.<Page<NewsResponse>>builder()
                .message("Get all news successfully")
                .result(newsService.getAllNews(keyword, category, status, page, size, sortBy, sortDir))
                .build();
    }

    @GetMapping("/admin/news/{id}")
    public ApiResponse<NewsResponse> getNewsById(@PathVariable String id) {
        return ApiResponse.<NewsResponse>builder()
                .message("Get news successfully")
                .result(newsService.getNewsById(id))
                .build();
    }

    @PutMapping("/admin/news/{id}")
    public ApiResponse<NewsResponse> updateNews(@PathVariable String id,
                                                 @RequestBody @Valid NewsRequest request) {
        return ApiResponse.<NewsResponse>builder()
                .message("News updated successfully")
                .result(newsService.updateNews(id, request))
                .build();
    }

    @DeleteMapping("/admin/news/{id}")
    public ApiResponse<Void> deleteNews(@PathVariable String id) {
        newsService.deleteNews(id);
        return ApiResponse.<Void>builder()
                .message("News deleted successfully")
                .build();
    }
}
