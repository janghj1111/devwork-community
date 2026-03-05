package com.example.community.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * 댓글 작성 요청 DTO.
 * parentId가 있으면 대댓글.
 */
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class CommentCreateRequest {

    @NotBlank(message = "댓글 내용을 입력해 주세요.")
    private String content;

    @NotNull(message = "게시글 정보가 없습니다.")
    private Long postId;

    /** 대댓글일 때 부모 댓글 ID, 없으면 null */
    private Long parentId;
}
