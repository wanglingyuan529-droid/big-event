package com.example.sb.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.example.sb.entity.User;

public interface UserService extends IService<User> {
    void register(String username, String password);
    String login(String username, String password);
}