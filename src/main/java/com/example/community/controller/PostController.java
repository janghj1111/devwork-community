package com.example.community.controller;

import com.example.community.dto.*;
import com.example.community.service.CommentService;
import com.example.community.service.MemberService;
import com.example.community.service.PostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * 게시글 목록/상세/작성/수정/삭제 요청 처리.
 * 본인 글만 수정·삭제 가능 (서비스 단에서 검증).
 */
@Controller
@RequestMapping("/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;
    private final MemberService memberService;
    private final CommentService commentService;

    /** 목록 (페이징, 제목/작성자 검색) */
    @GetMapping
    public String list(
        @PageableDefault(size = 10, sort = "createdDate") Pageable pageable,
        @RequestParam(required = false) String keyword,
        Model model
    ) {
        Page<PostListResponse> page = postService.getList(pageable, keyword);
        model.addAttribute("pageTitle", "게시글 목록");
        model.addAttribute("page", page);
        model.addAttribute("keyword", keyword != null ? keyword : "");
        return "post/list";
    }

    /** 상세 */
    @GetMapping("/{id}")
    public String detail(
        @PathVariable Long id,
        @AuthenticationPrincipal UserDetails userDetails,
        Model model
    ) {
        PostResponse post = postService.getPostWithViewCount(id);
        boolean isAuthor = userDetails != null && post.getAuthorEmail().equals(userDetails.getUsername());
        Long currentMemberId = userDetails != null ? memberService.getMemberByEmail(userDetails.getUsername()).getId() : null;
        model.addAttribute("pageTitle", post.getTitle());
        model.addAttribute("post", post);
        model.addAttribute("isAuthor", isAuthor);
        model.addAttribute("comments", commentService.getCommentsByPostId(id));
        model.addAttribute("commentRequest", new CommentCreateRequest("", id, null));
        model.addAttribute("currentMemberId", currentMemberId);
        return "post/detail";
    }

    /** 작성 폼 */
    @GetMapping("/write")
    public String writeForm(Model model) {
        model.addAttribute("pageTitle", "글 작성");
        model.addAttribute("request", new PostCreateRequest(null, null));
        return "post/form";
    }

    /** 작성 처리 */
    @PostMapping("/write")
    public String write(
        @Valid @ModelAttribute("request") PostCreateRequest request,
        BindingResult bindingResult,
        @AuthenticationPrincipal UserDetails userDetails,
        Model model,
        RedirectAttributes redirectAttributes
    ) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("pageTitle", "글 작성");
            return "post/form";
        }
        Long authorId = memberService.getMemberByEmail(userDetails.getUsername()).getId();
        Long postId = postService.create(authorId, request);
        redirectAttributes.addFlashAttribute("message", "글이 등록되었습니다.");
        return "redirect:/posts/" + postId;
    }

    /** 수정 폼 */
    @GetMapping("/{id}/edit")
    public String editForm(
        @PathVariable Long id,
        @AuthenticationPrincipal UserDetails userDetails,
        Model model,
        RedirectAttributes redirectAttributes
    ) {
        Long currentId = memberService.getMemberByEmail(userDetails.getUsername()).getId();
        PostResponse post = PostResponse.from(postService.getPostEntity(id));
        if (!post.getAuthorId().equals(currentId)) {
            redirectAttributes.addFlashAttribute("errorMessage", "본인 글만 수정할 수 있습니다.");
            return "redirect:/posts/" + id;
        }
        model.addAttribute("pageTitle", "글 수정");
        model.addAttribute("post", post);
        model.addAttribute("request", new PostUpdateRequest(post.getTitle(), post.getContent()));
        return "post/form-edit";
    }

    /** 수정 처리 */
    @PostMapping("/{id}/edit")
    public String edit(
        @PathVariable Long id,
        @Valid @ModelAttribute("request") PostUpdateRequest request,
        BindingResult bindingResult,
        @AuthenticationPrincipal UserDetails userDetails,
        Model model,
        RedirectAttributes redirectAttributes
    ) {
        Long currentId = memberService.getMemberByEmail(userDetails.getUsername()).getId();
        if (bindingResult.hasErrors()) {
            PostResponse post = PostResponse.from(postService.getPostEntity(id));
            model.addAttribute("pageTitle", "글 수정");
            model.addAttribute("post", post);
            return "post/form-edit";
        }
        try {
            postService.update(id, currentId, request);
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/posts/" + id;
        }
        redirectAttributes.addFlashAttribute("message", "글이 수정되었습니다.");
        return "redirect:/posts/" + id;
    }

    /** 삭제 */
    @PostMapping("/{id}/delete")
    public String delete(
        @PathVariable Long id,
        @AuthenticationPrincipal UserDetails userDetails,
        RedirectAttributes redirectAttributes
    ) {
        Long currentId = memberService.getMemberByEmail(userDetails.getUsername()).getId();
        try {
            postService.delete(id, currentId);
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/posts/" + id;
        }
        redirectAttributes.addFlashAttribute("message", "글이 삭제되었습니다.");
        return "redirect:/posts";
    }
}
