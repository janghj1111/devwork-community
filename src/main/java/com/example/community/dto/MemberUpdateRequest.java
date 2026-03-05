package com.example.community.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * 회원 정보 수정 요청 DTO (이름, 비밀번호 변경용).
 */
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class MemberUpdateRequest {

    @NotBlank(message = "이름을 입력해 주세요.")
    @Size(max = 50)
    private String name;

    /** 비밀번호 변경 시에만 값 존재. 빈 문자열이면 변경 안 함 */
    @Size(min = 4, max = 100, message = "비밀번호는 4자 이상 100자 이하여야 합니다.")
    private String newPassword;
}
