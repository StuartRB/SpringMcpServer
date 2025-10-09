package com.example.mcp.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
@Schema(description = "A fun dog")
public class Dog {
    private String id;

    @Schema(
            description = "The dog's name",
            example = "Maisie"
    )
    private String name;
    private int age;
    private String gender;
    private String breed;
}
