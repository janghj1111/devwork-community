package com.example.community.service;

import com.example.community.domain.Member;
import com.example.community.domain.Post;
import com.example.community.dto.PostCreateRequest;
import com.example.community.dto.PostListResponse;
import com.example.community.dto.PostResponse;
import com.example.community.dto.PostUpdateRequest;
import com.example.community.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 게시글 비즈니스 로직.
 * 본인 글만 수정/삭제 가능하도록 작성자 ID 검증.
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PostService {

    private final PostRepository postRepository;
    private final MemberService memberService;

    @Transactional
    public Long create(Long authorId, PostCreateRequest request) {
        Member author = memberService.getMemberById(authorId);
        Post post = Post.builder()
            .title(request.getTitle())
            .content(request.getContent())
            .author(author)
            .build();
        return postRepository.save(post).getId();
    }

    /** 상세 조회 (조회수 증가) */
    @Transactional
    public PostResponse getPostWithViewCount(Long postId) {
        Post post = postRepository.findById(postId)
            .orElseThrow(() -> new IllegalArgumentException("게시글을 찾을 수 없습니다."));
        post.increaseViewCount();
        return PostResponse.from(post);
    }

    public Post getPostEntity(Long postId) {
        return postRepository.findById(postId)
            .orElseThrow(() -> new IllegalArgumentException("게시글을 찾을 수 없습니다."));
    }

    /** 페이징 목록 (검색 키워드 없으면 전체, 있으면 제목 또는 작성자명 검색) */
    public Page<PostListResponse> getList(Pageable pageable, String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return postRepository.findAllByOrderByCreatedDateDesc(pageable)
                .map(PostListResponse::from);
        }
        return postRepository.searchByTitleOrAuthorName(keyword.trim(), pageable)
            .map(PostListResponse::from);
    }

    @Transactional
    public void update(Long postId, Long requesterId, PostUpdateRequest request) {
        Post post = getPostEntity(postId);
        if (!post.getAuthor().getId().equals(requesterId)) {
            throw new IllegalArgumentException("본인 글만 수정할 수 있습니다.");
        }
        post.update(request.getTitle(), request.getContent());
    }

    @Transactional
    public void delete(Long postId, Long requesterId) {
        Post post = getPostEntity(postId);
        if (!post.getAuthor().getId().equals(requesterId)) {
            throw new IllegalArgumentException("본인 글만 삭제할 수 있습니다.");
        }
        postRepository.delete(post);
    }
}
