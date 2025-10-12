package com.example.mcp.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class Individual {
    private String id;
    private String name;
    private String emailAddress;
    private String dateOfBirth;
}
