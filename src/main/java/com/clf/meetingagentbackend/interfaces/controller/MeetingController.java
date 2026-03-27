package com.clf.meetingagentbackend.interfaces.controller;

import com.clf.meetingagentbackend.application.workflow.MeetingAgentWorkflow;
import com.clf.meetingagentbackend.infrastructure.ai.dto.MeetingResult;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/meeting")
public class MeetingController {

    @Resource
    private MeetingAgentWorkflow meetingAgentWorkflow;

    @PostMapping("/summary")
    public MeetingResult summary(@RequestBody String content) {
        return meetingAgentWorkflow.generateSummary(content);
    }

}
