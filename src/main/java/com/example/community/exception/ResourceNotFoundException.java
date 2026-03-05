package com.example.community.exception;

/**
 * 요청한 리소스(게시글, 회원 등)를 찾을 수 없을 때 사용하는 예외.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
