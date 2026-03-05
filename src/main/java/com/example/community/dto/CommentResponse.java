package com.example.community.dto;

import com.example.community.domain.Comment;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 댓글 응답 DTO (대댓글 계층 포함).
 */
@Getter
@Builder
public class CommentResponse {

    private Long id;
    private String content;
    private Long authorId;
    private String authorName;
    private Long parentId;
    private LocalDateTime createdDate;
    @Builder.Default
    private List<CommentResponse> children = new ArrayList<>();

    public static CommentResponse from(Comment comment) {
        return CommentResponse.builder()
            .id(comment.getId())
            .content(comment.getContent())
            .authorId(comment.getAuthor().getId())
            .authorName(comment.getAuthor().getName())
            .parentId(comment.getParent() != null ? comment.getParent().getId() : null)
            .createdDate(comment.getCreatedDate())
            .children(comment.getChildren().stream().map(CommentResponse::from).collect(Collectors.toList()))
            .build();
    }
}
