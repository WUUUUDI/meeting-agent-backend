package com.clf.meetingagentbackend.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "volcengine.ark")
public class VolcengineProperties {

    private String apiKey;
    private String baseUrl;
    private String model;

}