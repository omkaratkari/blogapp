package com.blogapp.dto;

import lombok.*;
import java.time.LocalDateTime;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class PostResponse {
    private Long id;
    private String title;
    private String content;
    private String imageUrl;
    private String authorName;
    private String categoryName;
    private int commentCount;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
