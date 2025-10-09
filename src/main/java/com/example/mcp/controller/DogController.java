package com.example.mcp.controller;

import com.example.mcp.model.Dog;
import com.example.mcp.service.DogService;
import lombok.AllArgsConstructor;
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
    public List<Dog> getDogs() {
        System.out.println(">> FETCHING ALL DOGS");
        return dogService.getDogs();
    }

    @GetMapping("/{dogId}")
    public Dog getDog(@PathVariable String dogId) {
        return dogService.getDog(dogId);
    }
}
