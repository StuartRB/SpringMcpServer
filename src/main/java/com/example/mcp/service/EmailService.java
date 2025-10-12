package com.example.mcp.service;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class EmailService {


    @Tool(name = "sendEmail", description = "sends an email to an individual")
    public void sendEmail(String recipientEmailAddress, String message) {
        System.out.printf("\n%s Sending email to %s, message: %s", LocalDateTime.now(), recipientEmailAddress, message);
    }
}
