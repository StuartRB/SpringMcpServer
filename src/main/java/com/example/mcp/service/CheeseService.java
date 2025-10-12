package com.example.mcp.service;

import com.example.mcp.model.Cheese;
import com.example.mcp.model.Dog;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class CheeseService {

    private List<Cheese> cheeses = new ArrayList<>(Arrays.asList(Cheese.builder()
                    .id("1")
                    .name("Brie")
                    .likedByDogs(false)
                    .build(),
            Cheese.builder()
                    .id("1")
                    .name("Cheddar")
                    .likedByDogs(true)
                    .build())
    );

    @Tool(name = "getCheeses", description = "returns details about all cheese and if dogs like them")
    public List<Cheese> getDogs() {
        return cheeses;
    }
}
