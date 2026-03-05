package com.example.community.dto;

import com.example.community.domain.Post;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

/**
 * 게시글 상세 응답 DTO.
 */
@Getter
@Builder
public class PostResponse {

    private Long id;
    private String title;
    private String content;
    private Long authorId;
    private String authorName;
    private String authorEmail;
    private long viewCount;
    private LocalDateTime createdDate;
    private LocalDateTime lastModifiedDate;

    public static PostResponse from(Post post) {
        return PostResponse.builder()
            .id(post.getId())
            .title(post.getTitle())
            .content(post.getContent())
            .authorId(post.getAuthor().getId())
            .authorName(post.getAuthor().getName())
            .authorEmail(post.getAuthor().getEmail())
            .viewCount(post.getViewCount())
            .createdDate(post.getCreatedDate())
            .lastModifiedDate(post.getLastModifiedDate())
            .build();
    }
}
