package com.practice.controller;

import com.practice.dto.UserDto;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/profile")
public class ProfileController {

    // Giả lập lấy thông tin user bất kỳ
    @GetMapping("/{username}")
    @PostAuthorize("returnObject.username == authentication.name")
    public UserDto getUserProfile(@PathVariable String username) {
        // Trong thực tế sẽ gọi DB để lấy dữ liệu
        return new UserDto(username, username + "@example.com");
    }
}
