package com.ruoyu.example.common.service;

import com.ruoyu.example.common.model.User;

import java.io.Serializable;

/**
 * 用户服务
 */
public interface UserService {

    /**
     * 获取用户
     *
     * @param user
     * @return
     */
    User getUser(User user);
}
