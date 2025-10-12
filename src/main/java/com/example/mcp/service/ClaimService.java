package com.example.mcp.service;

import com.example.mcp.model.Claim;
import com.example.mcp.model.Individual;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ClaimService {

    private final Claim claim000999 = Claim.builder()
            .claimId("213456")
            .claimNumber("000999")
            .policyType("auto")
            .status("AWAITING_PHOTO_FROM_POLICYHOLDER")
            .policyHolder(Individual.builder()
                    .id("12334")
                    .name("Stuart Burnside")
                    .dateOfBirth("16/06/1901")
                    .emailAddress("stuart.legend@legend.ai")
                    .build())
            .agent(Individual.builder()
                    .id("agent1")
                    .name("Tommy Wild")
                    .build())
            .build();


    @Tool(name = "getClaimDetail", description = "returns detailed information about a claim")
    public Claim getClaim(String claimNumber) {
        return switch (claimNumber) {
            case "000999" -> claim000999;
            default -> null;
        };
    }

    @Tool(name = "createClaimNoteMessage", description = "sends a claim note to the claim file for tracking and notification")
    public void sendClaimNote(String claimNumber, String messageText){
        System.out.printf("\n%s Adding claim note to claim: %s, message: %s%n", LocalDateTime.now(), claimNumber, messageText);
    }
}
