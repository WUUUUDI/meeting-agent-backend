package com.clf.meetingagentbackend.config;

import com.volcengine.ark.runtime.service.ArkService;
import okhttp3.ConnectionPool;
import okhttp3.Dispatcher;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.TimeUnit;

@Configuration
public class VolcengineConfig {

//    @Bean
//    public ArkService arkService(VolcengineProperties properties) {
//
//        ConnectionPool connectionPool =
//                new ConnectionPool(5, 1, TimeUnit.SECONDS);
//
//        Dispatcher dispatcher = new Dispatcher();
//
//        return ArkService.builder()
//                .dispatcher(dispatcher)
//                .connectionPool(connectionPool)
//                .baseUrl(properties.getBaseUrl())
//                .apiKey(properties.getApiKey())
//                .build();
//    }
}
