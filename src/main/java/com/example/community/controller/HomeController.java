package com.example.community.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * 홈(메인) 페이지 요청 처리.
 * 1단계에서 레이아웃 연동 확인용으로 사용하며, 8단계에서 메뉴/대시보드로 확장할 수 있습니다.
 */
@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("pageTitle", "홈");
        return "index";
    }
}
