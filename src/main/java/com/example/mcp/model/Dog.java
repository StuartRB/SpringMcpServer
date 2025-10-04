package com.example.mcp.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class Dog {
    private String id;
    private String name;
    private int age;
    private String gender;
    private String breed;
}
