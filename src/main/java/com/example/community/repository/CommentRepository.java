package com.example.community.repository;

import com.example.community.domain.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * 댓글 DB 접근.
 * 게시글별 댓글 조회 시 부모만 조회 후 자식은 Entity 연관으로 로드.
 */
public interface CommentRepository extends JpaRepository<Comment, Long> {

    /** 해당 게시글의 최상위 댓글만 (대댓글 제외) 생성일 순 */
    List<Comment> findByPostIdAndParentIsNullOrderByCreatedDateAsc(Long postId);
}
