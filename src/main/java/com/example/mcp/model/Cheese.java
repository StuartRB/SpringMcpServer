package com.example.mcp.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
@Schema(description = "A fun dog")
public class Cheese {
    private String id;
    private String name;
    private boolean likedByDogs;
}
