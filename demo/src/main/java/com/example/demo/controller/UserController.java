package com.example.demo.controller;

import com.example.demo.pojo.Result;
import com.example.demo.service.UserService;

import jakarta.validation.constraints.Pattern;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {

    private static final String CREDENTIAL_PATTERN = "^\\S{5,16}$";

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public Result<Void> register(
            @RequestParam("username") @Pattern(regexp = CREDENTIAL_PATTERN) String username,
            @RequestParam("password") @Pattern(regexp = CREDENTIAL_PATTERN) String password) {
        if (!userService.register(username, password)) {
            return Result.error("用户名已被占用");
        }
        return Result.success();
    }

    @PostMapping("/login")
    public Result<String> login(
            @RequestParam("username") @Pattern(regexp = CREDENTIAL_PATTERN) String username,
            @RequestParam("password") @Pattern(regexp = CREDENTIAL_PATTERN) String password) {
        String token = userService.login(username, password);
        if (token == null) {
            return Result.error("用户名或密码错误");
        }
        return Result.success(token);
    }
}
