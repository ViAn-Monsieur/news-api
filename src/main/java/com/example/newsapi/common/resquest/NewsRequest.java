package com.example.newsapi.common.resquest;

import jakarta.validation.constraints.NotBlank;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class NewsRequest {
    @NotBlank(message = "Title is required")
    String title;

    String content;
    String author;
    String category;
    String thumbnailUrl;
    String status;
}
