package com.example.community.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * 게시글 수정 요청 DTO.
 */
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class PostUpdateRequest {

    @NotBlank(message = "제목을 입력해 주세요.")
    @Size(max = 200)
    private String title;

    @NotBlank(message = "내용을 입력해 주세요.")
    private String content;
}
