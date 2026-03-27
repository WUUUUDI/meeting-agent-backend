package com.clf.meetingagentbackend.infrastructure.ai;

import com.clf.meetingagentbackend.config.VolcengineProperties;
import com.volcengine.ark.runtime.model.completion.chat.*;
import com.volcengine.ark.runtime.service.ArkService;
import jakarta.annotation.Resource;
import okhttp3.ConnectionPool;
import okhttp3.Dispatcher;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Component
public class VolcengineClient {

    @Resource
    private VolcengineProperties properties;


    // ===== 普通调用 =====
    public String chat(String prompt) {
        ConnectionPool connectionPool = new ConnectionPool(5, 1, TimeUnit.SECONDS);
        Dispatcher dispatcher = new Dispatcher();
        ArkService service = ArkService.builder()
                .dispatcher(dispatcher)
                .connectionPool(connectionPool)
                .baseUrl(properties.getBaseUrl())
                .apiKey(properties.getApiKey())
                .build();

        try {
            List<ChatMessage> messages = new ArrayList<>();
            ChatMessage systemMessage = ChatMessage.builder()
                    .role(ChatMessageRole.SYSTEM)
                    .content("你是人工智能助手.")
                    .build();
            ChatMessage userMessage = ChatMessage.builder()
                    .role(ChatMessageRole.USER)
                    .content(prompt)
                    .build();
            messages.add(systemMessage);
            messages.add(userMessage);

            ChatCompletionRequest chatCompletionRequest = ChatCompletionRequest.builder()
                    .model(properties.getModel())
                    .messages(messages)
                    .build();

            ChatCompletionResult response = service.createChatCompletion(chatCompletionRequest);
            if (response == null || response.getChoices() == null || response.getChoices().isEmpty()) {
                return "";
            }
            ChatMessage message = response.getChoices().get(0).getMessage();
            return message == null ? "" : message.getContent().toString();
        } finally {
            service.shutdownExecutor();
        }
    }

}