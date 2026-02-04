package org.example.model;

public class Bird extends Animal {
    public Bird(String name, String species, int age) {
        super(name, species, age);
    }

    @Override
    public String getSound() {
        return "Tweet!";
    }
}