package com.example.mcp.service;

import com.example.mcp.model.Dog;
import lombok.AllArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Service
public class DogService {

    private List<Dog> dogs = new ArrayList<>(Arrays.asList(Dog.builder()
                    .id("1")
                    .age(5)
                    .breed("Border Collie")
                    .name("Maisie")
                    .gender("F")
                    .build(),
            Dog.builder()
                    .id("2")
                    .age(10)
                    .breed("Mix")
                    .name("Buster")
                    .gender("M")
                    .build()));

    @Tool(name="getDogs", description = "returns details about all dogs with funny names")
    public List<Dog> getDogs() {
        return dogs;
    }

    public Dog getDog(String dogId) {
        return dogs.stream()
                .filter(dog -> dog.getId().equalsIgnoreCase(dogId))
                .findFirst()
                .orElse(Dog.builder().id("999").name("SuperDog").build());
    }

    @Tool(name="addDog", description = "adds a new dog to the dog store")
    public void addDog(Dog dog) {
        dogs.add(dog);
    }
}
