package com.example.mcp.service;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

@Service
public class EmailService {


    @Tool(name = "sendEmail", description = "sends an email to an individual")
    public void sendEmail(String recipientEmailAddress, String message) {
        System.out.println("sending email to: " + recipientEmailAddress);
        System.out.println("message: " + message);
    }
}
