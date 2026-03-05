package com.example.community.dto;

import com.example.community.domain.Member;
import com.example.community.domain.MemberRole;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

/**
 * 회원 정보 응답 DTO (비밀번호 제외).
 */
@Getter
@Builder
public class MemberResponse {

    private Long id;
    private String email;
    private String name;
    private MemberRole role;
    private LocalDateTime createdDate;
    private LocalDateTime lastModifiedDate;

    public static MemberResponse from(Member member) {
        return MemberResponse.builder()
            .id(member.getId())
            .email(member.getEmail())
            .name(member.getName())
            .role(member.getRole())
            .createdDate(member.getCreatedDate())
            .lastModifiedDate(member.getLastModifiedDate())
            .build();
    }
}
