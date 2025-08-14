package com.ruoyu.example.provider;

import com.ruoyu.example.common.service.UserService;
import com.ruoyu.yurpc.RpcApplication;
import com.ruoyu.yurpc.register.LocalRegistry;
import com.ruoyu.yurpc.server.HttpServer;
import com.ruoyu.yurpc.server.VertxHttpServer;

/**
 * 简易服务提供者示例
 */
public class EasyProviderExample {
    public static void main(String[] args) {
        // RPC 框架初始化
        RpcApplication.init();

        // 注册服务
        LocalRegistry.register(UserService.class.getName(), UserServiceImpl.class);

        // 启动 web 服务
        HttpServer httpServer = new VertxHttpServer();
        httpServer.doStart(8080);
    }
}
