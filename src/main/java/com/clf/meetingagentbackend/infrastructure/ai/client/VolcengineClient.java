package com.clf.meetingagentbackend.infrastructure.ai.client;

import com.clf.meetingagentbackend.config.VolcengineProperties;
import com.clf.meetingagentbackend.infrastructure.ai.dto.MeetingResult;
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

    private final String sysPrompt = "你是一个会议助手，请从以下内容中提取信息，并严格按照JSON格式返回：\n" +
            "\n" +
            "{\n" +
            "  \"summary\": \"\",\n" +
            "  \"todos\": [\n" +
            "    {\"owner\": \"\", \"task\": \"\", \"deadline\": \"\"}\n" +
            "  ],\n" +
            "  \"decisions\": [],\n" +
            "  \"risks\": []\n" +
            "}\n" +
            "\n" +
            "要求：\n" +
            "1. 只能返回JSON\n" +
            "2. 不要解释\n" +
            "3. 字段必须存在，没有就返回空\n" +
            "\n" +
            "会议内容：\n" +
            "{content}";

    // ===== 普通调用 =====
    public MeetingResult chat(String prompt) {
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
                    .content(sysPrompt)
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
                return null;
            }
            ChatMessage message = response.getChoices().get(0).getMessage();
            return message == null ? null : MeetingResult.parseStrToObj(message.getContent().toString());
        } finally {
            service.shutdownExecutor();
        }
    }

}