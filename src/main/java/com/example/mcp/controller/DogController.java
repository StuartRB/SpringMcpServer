package com.example.mcp.controller;

import com.example.mcp.model.Dog;
import com.example.mcp.service.DogService;
import lombok.AllArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("api/dogs")
public class DogController {

    private final DogService dogService;

    @GetMapping()
    @Tool(description = "fetches all dogs")
    public List<Dog> getDogs() {
        return dogService.getDogs();
    }

    @GetMapping("/{dogId}")
    @Tool(description = "fetches a  single dog")
    public Dog getDog(@PathVariable String dogId) {
        return dogService.getDog(dogId);
    }

//    @McpResource(uri = "static-info", description = "Simple static resource")
//    public String staticInfo() {
//        return "This is some static info that clients can fetch as a resource.";
//    } //1.1.0-snapshot
}
