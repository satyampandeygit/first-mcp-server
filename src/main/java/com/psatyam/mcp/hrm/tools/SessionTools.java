package com.psatyam.mcp.hrm.tools;

import com.psatyam.mcp.hrm.HrmApplication;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.stereotype.Component;

@Component
public class SessionTools {

    @McpTool(
            name = "get-conference-data",
            description = "Returns all conference sessions and schedule details"
    )
    public HrmApplication.Conference getConferenceData() {
        return null;
    }
}
