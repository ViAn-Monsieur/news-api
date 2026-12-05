package com.example.newsapi.common.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class NewsResponse {
    String id;
    String title;
    String content;
    String author;
    String category;
    String thumbnailUrl;
    String status;
    LocalDateTime createdAt;
    LocalDateTime updatedAt;
}
