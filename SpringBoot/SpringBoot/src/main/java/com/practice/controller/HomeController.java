package com.practice.controller;

import com.practice.entity.Account;
import com.practice.entity.UserEntity;
import com.practice.repository.AccountRepository;
import org.springframework.stereotype.Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
public class HomeController {

    @Autowired
    private AccountRepository accountRepository;

    @GetMapping("/hello")
    public String sayHello(Model model) {
        String message = "Hi Thymeleaf!";
        //2.2.	Hiển thị dữ liệu từ Model:
        UserEntity currentUser = new UserEntity("Nguyen A", "a.nguyen@example.com");
        model.addAttribute("mgs", message);
        model.addAttribute("user", currentUser);
        model.addAttribute("userInput", "<script>alert('Haha!');</script>");
        model.addAttribute("searchKeyword", "Spring Boot");
        List<Account> accounts =  accountRepository.findAll();
        model.addAttribute("accounts", accounts);
        model.addAttribute("userProfileUrl", "/user");
        model.addAttribute("avatarImage", "/img/avatar.jpg");
        model.addAttribute("isUrgent", true);
        return "Home"; // file template: greeting.html}
    }

    @GetMapping("/user")
    @ResponseBody
    public String user() {
        return "Chào USER!";
    }

    @GetMapping("/admin")
    @ResponseBody
    public String admin() {
        return "Chào ADMIN!";
    }
}
