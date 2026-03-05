package com.example.community.repository;

import com.example.community.domain.Member;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * 회원 DB 접근.
 */
public interface MemberRepository extends JpaRepository<Member, Long> {

    /** 이메일로 회원 조회 (로그인·중복 체크용) */
    Optional<Member> findByEmail(String email);

    /** 이메일 존재 여부 */
    boolean existsByEmail(String email);
}
