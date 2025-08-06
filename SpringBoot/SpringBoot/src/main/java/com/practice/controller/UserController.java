package com.practice.controller;

import com.practice.dto.UserDto;
import com.practice.dto.UserRequest;
import com.practice.entity.UserEntity;
import com.practice.service.UserService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

@Controller
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping
    public UserEntity create(@Valid @RequestBody UserRequest req) {
        return service.createUser(req);
    }

    @GetMapping("/{id}")
    public UserEntity getById(@PathVariable int id) {
        return service.getUser(id);
    }

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("user", new UserDto());
        return "register";
    }

    @PostMapping("/register")
    public String handleRegister(@Valid @ModelAttribute("user") UserDto user,
                                 BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "register";
        }
        model.addAttribute("user", user);
        return "success";
    }
    // Có thể thêm endpoint test lỗi nếu muốn
}

