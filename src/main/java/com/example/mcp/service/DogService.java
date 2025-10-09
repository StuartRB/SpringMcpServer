package com.example.mcp.service;

import com.example.mcp.model.Dog;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class DogService {

    private final List<Dog> dogs = List.of(Dog.builder()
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
                    .build());

    public List<Dog> getDogs() {
        return dogs;
    }

    public Dog getDog(String dogId) {
        return dogs.stream()
                .filter(dog -> dog.getId().equalsIgnoreCase(dogId))
                .findFirst()
                .orElse(Dog.builder().id("999").name("SuperDog").build());
    }
}
