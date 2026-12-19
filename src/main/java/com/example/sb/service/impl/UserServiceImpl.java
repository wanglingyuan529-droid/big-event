package com.example.sb.service.impl;

import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.example.sb.entity.User;
import com.example.sb.exception.BizException;
import com.example.sb.mapper.UserMapper;
import com.example.sb.service.UserService;
import com.example.sb.util.PasswordUtil;
import org.springframework.stereotype.Service;
import com.example.sb.util.JwtUtil;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
    private final JwtUtil jwtUtil;

    public UserServiceImpl(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    public String login(String username, String password) {
        User user = lambdaQuery().eq(User::getUsername, username).one();
        if (user == null || !user.getPassword().equals(PasswordUtil.md5(password))) {
            throw new BizException("用户名或密码错误");
        }
        return jwtUtil.create(user.getId(), user.getUsername());
    }

    @Override
    public void register(String username, String password) {
        User existing = lambdaQuery().eq(User::getUsername, username).one();
        if (existing != null) {
            throw new BizException("用户名已被占用");
        }
        User user = new User();
        user.setUsername(username);
        user.setPassword(PasswordUtil.md5(password));
        save(user);
    }
}
