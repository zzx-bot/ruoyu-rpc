package com.ruoyu.example.consumer;

import com.ruoyu.example.common.model.User;
import com.ruoyu.example.common.service.UserService;
import com.ruoyu.yurpc.config.RpcConfig;
import com.ruoyu.yurpc.proxy.ServiceProxyFactory;
import com.ruoyu.yurpc.utils.ConfigUtils;

/**
 * 简易服务消费者示例
 */
public class EasyConsumerExample {

    public static void main(String[] args) {
        RpcConfig rpcConfig = ConfigUtils.loadConfig(RpcConfig.class,"rpc");
        System.out.println(rpcConfig);

//        // 静态代理
//        UserService userService = new UserServiceProxy();

//        // 动态代理
//        UserService userService = ServiceProxyFactory.getProxy(UserService.class);
//        User user = new User();
//        user.setName("yupi");
//        // 调用
//        User newUser = userService.getUser(user);
//        if (newUser != null) {
//            System.out.println(newUser.getName());
//        } else {
//            System.out.println("user == null");
//        }
    }
}
