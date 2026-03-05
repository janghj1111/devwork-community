package com.example.community.controller;

import com.example.community.dto.MemberRegisterRequest;
import com.example.community.dto.MemberResponse;
import com.example.community.dto.MemberUpdateRequest;
import com.example.community.service.MemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * 회원가입, 내 정보 조회/수정, (관리자) 회원 목록 요청 처리.
 */
@Controller
@RequestMapping("/members")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    /** 회원가입 폼 */
    @GetMapping("/join")
    public String joinForm(Model model) {
        model.addAttribute("pageTitle", "회원가입");
        model.addAttribute("request", new MemberRegisterRequest(null, null, null));
        return "member/join";
    }

    /** 회원가입 처리 */
    @PostMapping("/join")
    public String join(
        @Valid @ModelAttribute("request") MemberRegisterRequest request,
        BindingResult bindingResult,
        Model model,
        RedirectAttributes redirectAttributes
    ) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("pageTitle", "회원가입");
            return "member/join";
        }
        try {
            memberService.join(request);
        } catch (IllegalArgumentException e) {
            model.addAttribute("pageTitle", "회원가입");
            model.addAttribute("errorMessage", e.getMessage());
            return "member/join";
        }
        redirectAttributes.addFlashAttribute("message", "회원가입이 완료되었습니다. 로그인해 주세요.");
        return "redirect:/members/login";
    }

    /** 로그인 폼 (실제 인증은 3단계 Security에서 처리) */
    @GetMapping("/login")
    public String loginForm(Model model) {
        model.addAttribute("pageTitle", "로그인");
        return "member/login";
    }

    /** 내 정보 조회. id가 없으면 로그인 사용자 본인 정보로 조회 */
    @GetMapping("/profile")
    public String profile(
        @RequestParam(required = false) Long id,
        @AuthenticationPrincipal UserDetails userDetails,
        Model model
    ) {
        Long memberId = id != null ? id : memberService.getMemberByEmail(userDetails.getUsername()).getId();
        MemberResponse member = memberService.getMemberResponse(memberId);
        model.addAttribute("pageTitle", "내 정보");
        model.addAttribute("member", member);
        model.addAttribute("updateRequest", new MemberUpdateRequest(member.getName(), ""));
        return "member/profile";
    }

    /** 내 정보 수정 */
    @PostMapping("/profile")
    public String updateProfile(
        @RequestParam Long id,
        @AuthenticationPrincipal UserDetails userDetails,
        @Valid @ModelAttribute("updateRequest") MemberUpdateRequest updateRequest,
        BindingResult bindingResult,
        Model model,
        RedirectAttributes redirectAttributes
    ) {
        // 본인만 수정 가능
        Long currentId = memberService.getMemberByEmail(userDetails.getUsername()).getId();
        if (!currentId.equals(id)) {
            redirectAttributes.addFlashAttribute("errorMessage", "본인 정보만 수정할 수 있습니다.");
            return "redirect:/members/profile?id=" + currentId;
        }
        if (bindingResult.hasErrors()) {
            MemberResponse member = memberService.getMemberResponse(id);
            model.addAttribute("pageTitle", "내 정보");
            model.addAttribute("member", member);
            return "member/profile";
        }
        memberService.updateMember(id, updateRequest);
        redirectAttributes.addFlashAttribute("message", "정보가 수정되었습니다.");
        return "redirect:/members/profile?id=" + id;
    }
}
