package com.ruoyu.example.provider;

import com.ruoyu.example.common.model.User;
import com.ruoyu.example.common.service.UserService;

/**
 * 用户服务实现类
 */
public class UserServiceImpl implements UserService {
    @Override
    public User getUser(User user) {
        System.out.println("用户名：" + user.getName());
        return user;
    }
}
