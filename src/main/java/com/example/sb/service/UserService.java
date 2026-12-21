package com.example.sb.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.example.sb.dto.UpdatePwdDTO;
import com.example.sb.dto.UserDTO;
import com.example.sb.entity.User;

public interface UserService extends IService<User> {
    void register(String username, String password);

    String login(String username, String password);

    void updateUser(UserDTO dto);

    void updateAvatar(String avatarUrl);

    void updatePassword(UpdatePwdDTO dto);
}