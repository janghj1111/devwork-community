package com.example.community.service;

import com.example.community.domain.Comment;
import com.example.community.domain.Member;
import com.example.community.domain.Post;
import com.example.community.dto.CommentCreateRequest;
import com.example.community.dto.CommentResponse;
import com.example.community.repository.CommentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 댓글 비즈니스 로직.
 * 본인 댓글만 삭제 가능.
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CommentService {

    private final CommentRepository commentRepository;
    private final PostService postService;
    private final MemberService memberService;

    @Transactional
    public Long create(Long authorId, CommentCreateRequest request) {
        Post post = postService.getPostEntity(request.getPostId());
        Member author = memberService.getMemberById(authorId);
        Comment parent = request.getParentId() != null
            ? commentRepository.findById(request.getParentId())
                .orElseThrow(() -> new IllegalArgumentException("부모 댓글을 찾을 수 없습니다."))
            : null;
        if (parent != null && !parent.getPost().getId().equals(post.getId())) {
            throw new IllegalArgumentException("해당 게시글의 댓글이 아닙니다.");
        }
        Comment comment = Comment.builder()
            .content(request.getContent())
            .post(post)
            .author(author)
            .parent(parent)
            .build();
        return commentRepository.save(comment).getId();
    }

    /** 게시글별 댓글 목록 (최상위만, 자식은 DTO에 포함) */
    public List<CommentResponse> getCommentsByPostId(Long postId) {
        return commentRepository.findByPostIdAndParentIsNullOrderByCreatedDateAsc(postId)
            .stream()
            .map(CommentResponse::from)
            .collect(Collectors.toList());
    }

    @Transactional
    public void delete(Long commentId, Long requesterId) {
        Comment comment = commentRepository.findById(commentId)
            .orElseThrow(() -> new IllegalArgumentException("댓글을 찾을 수 없습니다."));
        if (!comment.isWrittenBy(requesterId)) {
            throw new IllegalArgumentException("본인 댓글만 삭제할 수 있습니다.");
        }
        commentRepository.delete(comment);
    }
}
