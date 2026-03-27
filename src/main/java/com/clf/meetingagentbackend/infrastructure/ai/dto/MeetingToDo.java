package com.clf.meetingagentbackend.infrastructure.ai.dto;

import lombok.Data;

@Data
public class MeetingToDo {
    private String owner;
    private String task;
    private String deadline;
}
