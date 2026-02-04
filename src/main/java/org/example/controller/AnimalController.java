package org.example.controller;

import org.example.DB;
import org.example.model.Animal;
import org.example.model.Mammal;
import org.example.model.Bird;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import java.util.List;

@RestController
@RequestMapping("/api/animals")
public class AnimalController {
    private final DB db = new DB();

    public AnimalController() throws Exception {
        db.createTables();
    }

    @GetMapping
    public ResponseEntity<List<Animal>> getAllAnimals() {
        try {
            return ResponseEntity.ok(db.getAllAnimals());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{name}")
    public ResponseEntity<Animal> getAnimalByName(@PathVariable String name) {
        try {
            Animal animal = db.findAnimal(name);
            if (animal != null) {
                return ResponseEntity.ok(animal);
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping
    public ResponseEntity<?> addAnimal(@RequestBody AnimalRequest request) {
        try {
            Animal newAnimal;
            if (request.type.equalsIgnoreCase("Mammal")) {
                newAnimal = new Mammal(request.name, request.species, request.age);
            } else if (request.type.equalsIgnoreCase("Bird")) {
                newAnimal = new Bird(request.name, request.species, request.age);
            } else {
                return ResponseEntity.badRequest().body("Type must be 'Mammal' or 'Bird'");
            }

            db.insertAnimal(newAnimal);
            return ResponseEntity.status(HttpStatus.CREATED).body(newAnimal);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    @PutMapping("/{name}")
    public ResponseEntity<?> updateAnimalAge(@PathVariable String name,
                                             @RequestBody AgeUpdateRequest request) {
        try {
            db.updateAnimalAge(name, request.newAge);
            return ResponseEntity.ok("Age updated");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    @DeleteMapping("/{name}")
    public ResponseEntity<?> deleteAnimal(@PathVariable String name) {
        try {
            db.deleteAnimal(name);
            return ResponseEntity.ok("Animal deleted");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    static class AnimalRequest {
        public String name;
        public String species;
        public String type;
        public int age;
    }

    static class AgeUpdateRequest {
        public int newAge;
    }
}