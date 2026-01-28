package com.example.gatewayservice.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class WebController {

    @GetMapping("/")
    public String index2(Model model) {
        model.addAttribute("message", "기업 재생에너지 지원센터");
        return "index2";
    }

    @GetMapping("/login")
    public String login(Model model) {
        model.addAttribute("message", "로그인");
        return "login";
    }

    @GetMapping("/memberlist")
    public String memberlist(Model model) {
        model.addAttribute("message", "관리자 페이지");
        return "memberlist";
    }

    @GetMapping("/memberwrite")
    public String memberwrite(Model model) {
        model.addAttribute("message", "관리자 등록");
        return "memberwrite";
    }

    @GetMapping("/memberview")
    public String memberview(Model model) {
        model.addAttribute("message", "관리자 수정");
        return "memberview";
    }

    @GetMapping("/sellerlist")
    public String sellerlist(Model model) {
        model.addAttribute("message", "판매회원 관리");
        return "sellerlist";
    }

    @GetMapping("/sellerview")
    public String sellerview(Model model) {
        model.addAttribute("message", "판매회원 상세");
        return "sellerview";
    }
}
