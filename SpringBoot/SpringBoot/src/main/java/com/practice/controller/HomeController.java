package com.practice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "Trang chủ";
    }

    @GetMapping("/user")
    public String user() {
        return "Chào USER!";
    }

    @GetMapping("/admin")
    public String admin() {
        return "Chào ADMIN!";
    }
}
