package com.restaurant.backend.infrastructure.config;

import an.awesome.pipelinr.Command;
import an.awesome.pipelinr.Notification;
import an.awesome.pipelinr.Pipeline;
import an.awesome.pipelinr.Pipelinr;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PipelinrConfig {

    @Bean
    Pipeline pipeline(ObjectProvider<Command.Handler> commandHandlers,
                      ObjectProvider<Notification.Handler> notificationHandlers,
                      ObjectProvider<Command.Middleware> middlewares) {
        return new Pipelinr()
                // 使用显式的 Lambda 表达式 () -> 彻底消除编译器的歧义报错
                .with(() -> commandHandlers.orderedStream())
                .with(() -> notificationHandlers.orderedStream())
                .with(() -> middlewares.orderedStream());
    }
}