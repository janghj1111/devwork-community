package com.example.community;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Devwork Community 애플리케이션 진입점.
 * Spring Boot + Thymeleaf 기반 커뮤니티/게시판 웹 애플리케이션을 기동합니다.
 */
@SpringBootApplication
public class CommunityApplication {

    public static void main(String[] args) {
        SpringApplication.run(CommunityApplication.class, args);
    }
}
