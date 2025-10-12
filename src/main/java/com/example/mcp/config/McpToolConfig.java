package com.example.mcp.config;

import com.example.mcp.service.CheeseService;
import com.example.mcp.service.ClaimService;
import com.example.mcp.service.DogService;
import com.example.mcp.service.EmailService;
import lombok.AllArgsConstructor;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@AllArgsConstructor
public class McpToolConfig {

    private final ClaimService claimService;
    private final EmailService emailService;

    @Bean
    ToolCallbackProvider dogTools(DogService dogService, CheeseService cheeseService) {
        return MethodToolCallbackProvider
                .builder()
                .toolObjects(dogService, cheeseService, claimService, emailService)
                .build();
    }
}
