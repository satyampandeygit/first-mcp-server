package com.psatyam.mcp.hrm.resources;

import org.springframework.ai.mcp.annotation.McpResource;
import org.springframework.stereotype.Component;

@Component
public class ConferenceResources {
    @McpResource(
            name = "Confrence schedule",
            uri = "conference://schedule",
            mimeType = "application/json"
    )
    public String getSchedule() {
        return "{ \" schedule\": [] }";
    }
}
