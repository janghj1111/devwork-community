package com.example.community.controller;

import com.example.community.dto.CommentCreateRequest;
import com.example.community.service.CommentService;
import com.example.community.service.MemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * 댓글 작성/삭제 요청 처리 (폼 기반).
 * 본인 댓글만 삭제 가능.
 */
@Controller
@RequestMapping("/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;
    private final MemberService memberService;

    /** 댓글 작성 */
    @PostMapping
    public String add(
        @Valid @ModelAttribute("commentRequest") CommentCreateRequest request,
        @AuthenticationPrincipal UserDetails userDetails,
        RedirectAttributes redirectAttributes
    ) {
        Long authorId = memberService.getMemberByEmail(userDetails.getUsername()).getId();
        try {
            commentService.create(authorId, request);
            redirectAttributes.addFlashAttribute("message", "댓글이 등록되었습니다.");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/posts/" + request.getPostId();
    }

    /** 댓글 삭제 */
    @PostMapping("/{id}/delete")
    public String delete(
        @PathVariable Long id,
        @RequestParam Long postId,
        @AuthenticationPrincipal UserDetails userDetails,
        RedirectAttributes redirectAttributes
    ) {
        Long currentId = memberService.getMemberByEmail(userDetails.getUsername()).getId();
        try {
            commentService.delete(id, currentId);
            redirectAttributes.addFlashAttribute("message", "댓글이 삭제되었습니다.");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/posts/" + postId;
    }
}
