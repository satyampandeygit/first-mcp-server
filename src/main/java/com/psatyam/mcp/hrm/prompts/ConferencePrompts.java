package com.psatyam.mcp.hrm.prompts;

import org.springframework.ai.mcp.annotation.McpPrompt;
import org.springframework.stereotype.Component;

@Component
public class ConferencePrompts {
    @McpPrompt(
            name = "session-recommender",
            description = "Recommend sessions by interest"
    )
    public String getPrompt() {
        return "You are a helpful conference assistant....";
    }
}
