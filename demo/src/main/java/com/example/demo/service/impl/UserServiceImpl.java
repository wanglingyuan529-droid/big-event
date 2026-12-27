package com.example.demo.service.impl;

import java.nio.charset.StandardCharsets;

import com.example.demo.mapper.UserMapper;
import com.example.demo.pojo.User;
import com.example.demo.service.UserService;
import com.example.demo.utils.JwtUtil;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

@Service
public class UserServiceImpl implements UserService {

    private final JwtUtil jwtUtil;
    private final UserMapper userMapper;

    public UserServiceImpl(UserMapper userMapper, JwtUtil jwtUtil) {
        this.userMapper = userMapper;
        this.jwtUtil = jwtUtil;
    }

    @Override
    public boolean register(String username, String password) {
        String passwordHash = hashPassword(password);
        try {
            userMapper.insert(username, passwordHash);
            return true;
        } catch (DuplicateKeyException e) {
            // 数据库通过 username 的唯一索引拒绝重复注册。
            return false;
        }
    }

    @Override
    public String login(String username, String password) {
        User user = userMapper.findByUsername(username);
        if (user == null || !hashPassword(password).equals(user.getPassword())) {
            return null;
        }

        return jwtUtil.create(user.getId().longValue(), user.getUsername());
    }

    private String hashPassword(String password) {
        // 沿用课程的 32 位密码摘要格式，与现有数据库相容。
        return DigestUtils.md5DigestAsHex(password.getBytes(StandardCharsets.UTF_8));
    }
}
