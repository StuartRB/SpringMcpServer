package com.example.mcp.config;

import com.example.mcp.controller.DogController;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class McpConfig {

    @Bean
    ToolCallbackProvider toolCallbackProvider(DogController dogController) {
        return MethodToolCallbackProvider.builder()
                .toolObjects(dogController)
                .build();
    }
}
