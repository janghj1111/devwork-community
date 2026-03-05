package com.example.community.dto;

import com.example.community.domain.Post;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

/**
 * 게시글 목록 한 건 응답 DTO (페이징용).
 */
@Getter
@Builder
public class PostListResponse {

    private Long id;
    private String title;
    private String authorName;
    private long viewCount;
    private LocalDateTime createdDate;

    public static PostListResponse from(Post post) {
        return PostListResponse.builder()
            .id(post.getId())
            .title(post.getTitle())
            .authorName(post.getAuthor().getName())
            .viewCount(post.getViewCount())
            .createdDate(post.getCreatedDate())
            .build();
    }
}
