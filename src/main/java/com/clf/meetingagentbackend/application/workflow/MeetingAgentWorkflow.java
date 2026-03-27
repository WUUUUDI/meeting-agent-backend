package com.clf.meetingagentbackend.application.workflow;

import com.clf.meetingagentbackend.infrastructure.ai.client.VolcengineClient;
import com.clf.meetingagentbackend.infrastructure.ai.dto.MeetingResult;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

@Service
public class MeetingAgentWorkflow {

    @Resource
    private VolcengineClient volcengineClient;

    public MeetingResult generateSummary(String transcript) {
        return volcengineClient.chat("请总结会议内容：" + transcript);
    }

}
