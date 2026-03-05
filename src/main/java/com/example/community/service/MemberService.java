package com.example.community.service;

import com.example.community.domain.Member;
import com.example.community.domain.MemberRole;
import com.example.community.dto.MemberRegisterRequest;
import com.example.community.dto.MemberResponse;
import com.example.community.dto.MemberUpdateRequest;
import com.example.community.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 회원 비즈니스 로직.
 * 가입 시 중복 이메일 체크, 비밀번호 BCrypt 암호화 저장. 수정 시 본인만 변경 가능하도록 컨트롤러에서 검증.
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MemberService {

    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;

    /** 회원가입: 이메일 중복 시 예외, 비밀번호 암호화 후 저장 */
    @Transactional
    public Long join(MemberRegisterRequest request) {
        if (memberRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("이미 사용 중인 이메일입니다.");
        }
        String encodedPassword = passwordEncoder.encode(request.getPassword());
        Member member = Member.builder()
            .email(request.getEmail())
            .password(encodedPassword)
            .name(request.getName())
            .role(MemberRole.USER)
            .build();
        return memberRepository.save(member).getId();
    }

    /** 이메일로 회원 조회 */
    public Member getMemberByEmail(String email) {
        return memberRepository.findByEmail(email)
            .orElseThrow(() -> new IllegalArgumentException("회원을 찾을 수 없습니다."));
    }

    /** ID로 회원 조회 */
    public Member getMemberById(Long id) {
        return memberRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("회원을 찾을 수 없습니다."));
    }

    /** 회원 정보 응답 DTO */
    public MemberResponse getMemberResponse(Long id) {
        return MemberResponse.from(getMemberById(id));
    }

    /** 내 정보 수정: 이름·비밀번호(선택) 변경 */
    @Transactional
    public void updateMember(Long memberId, MemberUpdateRequest request) {
        Member member = getMemberById(memberId);
        member.changeName(request.getName());
        if (request.getNewPassword() != null && !request.getNewPassword().isBlank()) {
            member.changePassword(passwordEncoder.encode(request.getNewPassword()));
        }
    }
}
