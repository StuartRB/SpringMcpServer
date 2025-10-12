package com.example.mcp.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class Claim {
    private String claimId;
    private String claimNumber;
    private String policyType;
    private String status;
    private Individual policyHolder;
    private Individual agent;
}
