package com.example.sb.controller;

import com.example.sb.dto.RegisterDTO;
import com.example.sb.dto.UpdateAvatarDTO;
import com.example.sb.dto.UpdateGroup;
import com.example.sb.dto.UpdatePwdDTO;
import com.example.sb.dto.UserDTO;
import com.example.sb.service.UserService;
import com.example.sb.util.Result;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.sb.dto.LoginDTO;
import com.example.sb.vo.UserInfoVO;
import com.example.sb.util.UserContext;
import com.example.sb.entity.User;
import com.example.sb.exception.BizException;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/user")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public Result<Void> register(@RequestBody @Valid RegisterDTO dto) {
        userService.register(dto.username(), dto.password());
        return Result.ok();
    }

    @PostMapping("/login")
    public Result<String> login(@RequestBody @Valid LoginDTO dto) {
        return Result.ok(userService.login(dto.username(), dto.password()));
    }

    @GetMapping("/userInfo")
    public Result<UserInfoVO> userInfo() {
        User user = userService.getById(UserContext.get());
        if (user == null) {
            throw new BizException(401, "账号已不可用，请重新登录");
        }
        return Result.ok(new UserInfoVO(user.getId(), user.getUsername(),
                user.getNickname(), user.getEmail(), user.getUserPic()));
    }

    @PutMapping("/update")
    public Result<Void> update(@RequestBody @Validated(UpdateGroup.class) UserDTO dto) {
        userService.updateUser(dto);
        return Result.ok();
    }

    @PutMapping("/updateAvatar")
    public Result<Void> updateAvatar(@RequestBody @Valid UpdateAvatarDTO dto) {
        userService.updateAvatar(dto.avatarUrl());
        return Result.ok();
    }

    @PutMapping("/updatePassword")
    public Result<Void> updatePassword(@RequestBody @Valid UpdatePwdDTO dto) {
        userService.updatePassword(dto);
        return Result.ok();
    }
}
