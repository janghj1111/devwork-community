package com.example.community.repository;

import com.example.community.domain.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 * 게시글 DB 접근.
 * 제목 또는 작성자명 기준 검색 지원.
 */
public interface PostRepository extends JpaRepository<Post, Long> {

    /** 최신순 페이징 목록 */
    Page<Post> findAllByOrderByCreatedDateDesc(Pageable pageable);

    /** 제목 또는 작성자 이름으로 검색 (키워드가 비어 있으면 사용하지 않음, 서비스에서 분기) */
    @Query("SELECT p FROM Post p JOIN p.author a WHERE (:keyword IS NULL OR :keyword = '' OR p.title LIKE CONCAT('%', :keyword, '%') OR a.name LIKE CONCAT('%', :keyword, '%')) ORDER BY p.createdDate DESC")
    Page<Post> searchByTitleOrAuthorName(@Param("keyword") String keyword, Pageable pageable);
}
