package com.example.community.domain;

import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

/**
 * 생성일/수정일을 자동으로 관리하는 공통 엔티티 베이스.
 * 모든 엔티티가 이 클래스를 상속하면 createdDate, lastModifiedDate가 JPA Auditing으로 자동 설정됩니다.
 */
@Getter
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class BaseTimeEntity {

    /** 등록 일시 */
    @CreatedDate
    private LocalDateTime createdDate;

    /** 최종 수정 일시 */
    @LastModifiedDate
    private LocalDateTime lastModifiedDate;
}
