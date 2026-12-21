package com.example.sb.service.impl;

import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.example.sb.dto.UpdatePwdDTO;
import com.example.sb.dto.UserDTO;
import com.example.sb.entity.User;
import com.example.sb.exception.BizException;
import com.example.sb.mapper.UserMapper;
import com.example.sb.service.UserService;
import com.example.sb.util.PasswordUtil;
import com.example.sb.util.UserContext;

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

    @Override
    public void updateUser(UserDTO dto) {
        Long myId = UserContext.get();
        if (!myId.equals(dto.id())) {
            throw new BizException("只能修改自己的资料");
        }
        User changes = new User();
        changes.setId(myId);
        changes.setNickname(dto.nickname());
        changes.setEmail(dto.email());
        if (!updateById(changes)) {
            throw new BizException("资料未更新，请重新查看用户信息");
        }
    }

    @Override
    public void updateAvatar(String avatarUrl) {
        boolean changed = lambdaUpdate()
                .eq(User::getId, UserContext.get())
                .set(User::getUserPic, avatarUrl)
                .update();
        if (!changed)
            throw new BizException("头像未更新");
    }

    @Override
    public void updatePassword(UpdatePwdDTO dto) {
        if (!dto.newPwd().equals(dto.rePwd())) {
            throw new BizException("两次密码不一致");
        }
        Long myId = UserContext.get();
        User user = getById(myId);
        String oldDigest = PasswordUtil.md5(dto.oldPwd());
        if (user == null || !oldDigest.equals(user.getPassword())) {
            throw new BizException("旧密码错误");
        }
        if (dto.newPwd().equals(dto.oldPwd())) {
            throw new BizException("新密码和旧密码相同");
        }
        boolean changed = lambdaUpdate()
                .eq(User::getId, myId)
                .eq(User::getPassword, oldDigest)
                .set(User::getPassword, PasswordUtil.md5(dto.newPwd()))
                .update();
        if (!changed)
            throw new BizException("密码未更新，请重新登录后再试");
    }
}
