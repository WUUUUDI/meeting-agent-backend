package com.clf.meetingagentbackend.infrastructure.ai.dto;

import cn.hutool.json.JSONUtil;
import lombok.Data;

import java.util.List;

@Data
public class MeetingResult {
    private String summary;
    private List<MeetingToDo> todos;
    private List<String> decisions;
    private List<String> risks;

    public static MeetingResult parseStrToObj(String json) {
        return JSONUtil.toBean(json, MeetingResult.class);
    }

}
