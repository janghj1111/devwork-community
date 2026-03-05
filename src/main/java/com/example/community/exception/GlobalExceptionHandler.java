package com.example.community.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * 전역 예외 처리.
 * IllegalArgumentException 등 비즈니스 예외를 사용자에게 메시지로 전달하고, 기타 예외는 에러 페이지로 안내.
 */
@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {

    /** 비즈니스 규칙 위반 (본인 글만 수정 가능, 중복 이메일 등) */
    @ExceptionHandler(IllegalArgumentException.class)
    public String handleIllegalArgument(IllegalArgumentException ex, RedirectAttributes redirectAttributes) {
        log.warn("비즈니스 예외: {}", ex.getMessage());
        redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
        // 요청 경로를 모르므로 루트로 보냄. 컨트롤러에서 이미 redirect 하는 경우에는 해당 redirect가 우선됨.
        return "redirect:/";
    }

    /** 404 등 리소스 없음 */
    @ExceptionHandler(ResourceNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleNotFound(ResourceNotFoundException ex, Model model) {
        log.warn("리소스 없음: {}", ex.getMessage());
        model.addAttribute("message", ex.getMessage());
        return "error/404";
    }

    /** 기타 예외는 500 에러 페이지 */
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public String handleException(Exception ex, Model model) {
        log.error("서버 오류", ex);
        model.addAttribute("message", "일시적인 오류가 발생했습니다. 잠시 후 다시 시도해 주세요.");
        return "error/500";
    }
}
