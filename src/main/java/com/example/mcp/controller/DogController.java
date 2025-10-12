package com.example.mcp.controller;

import com.example.mcp.model.Dog;
import com.example.mcp.service.DogService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("api/dogs")
public class DogController {

    private final DogService dogService;

    @Operation(summary = "Get all dogs")
    @GetMapping()
    public List<Dog> getDogs() {
        System.out.println(">> FETCHING ALL DOGS");
        return dogService.getDogs();
    }

    @Operation(summary = "Add a dogs")
    @PostMapping()
    public void addDog(@RequestBody Dog dog) {
        System.out.println(">> ADDING A DOGS WITH ID: " + dog.toString());
        dogService.addDog(dog);
    }

    @GetMapping("/{dogId}")
    public Dog getDog(@PathVariable String dogId) {
        return dogService.getDog(dogId);
    }
}
