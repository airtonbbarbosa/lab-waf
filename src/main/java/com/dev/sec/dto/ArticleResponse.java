package com.dev.sec.dto;

import java.time.OffsetDateTime;

import com.dev.sec.entity.Article;

public record ArticleResponse(

        long id,
        String title,
        String content,
        OffsetDateTime createdAt,
        OffsetDateTime updatedAt

) {

    public static ArticleResponse fromEntity(Article article) {
        return new ArticleResponse(
                article.getId(),
                article.getTitle(),
                article.getContent(),
                article.getCreatedAt(),
                article.getUpdatedAt());
    }

}
