package com.example.petmanager.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class UpdatePetRequest {

    @NotBlank(message = "name is required")
    private String name;

    @NotBlank(message = "species is required")
    private String species;

    @Min(value = 0, message = "age must be greater than or equal to 0")
    private Integer age;

    private String ownerName;

    public UpdatePetRequest() {
    }

    public String getName() {
        return name;
    }

    public String getSpecies() {
        return species;
    }

    public Integer getAge() {
        return age;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }
}
