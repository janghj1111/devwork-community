package com.example.community.domain;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * 회원 엔티티.
 * 이메일 기준 로그인, 권한(USER/ADMIN), 생성/수정일은 BaseTimeEntity에서 자동 관리.
 */
@Entity
@Table(name = "members", uniqueConstraints = {
    @UniqueConstraint(columnNames = "email")
})
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Member extends BaseTimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Column(nullable = false, length = 255)
    private String password;

    @Column(nullable = false, length = 50)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private MemberRole role = MemberRole.USER;

    @Builder
    public Member(String email, String password, String name, MemberRole role) {
        this.email = email;
        this.password = password;
        this.name = name;
        this.role = role != null ? role : MemberRole.USER;
    }

    /** 비밀번호 변경 (암호화된 값으로 저장) */
    public void changePassword(String encodedPassword) {
        this.password = encodedPassword;
    }

    /** 이름 수정 */
    public void changeName(String name) {
        this.name = name;
    }
}
