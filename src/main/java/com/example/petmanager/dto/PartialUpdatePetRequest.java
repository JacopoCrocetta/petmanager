package com.example.petmanager.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;

@Schema(description = "Request body for partially updating a pet")
public class PartialUpdatePetRequest {

    @Schema(description = "Pet name", example = "Milo Updated", nullable = true)
    private String name;

    @Schema(description = "Pet species", example = "Dog", nullable = true)
    private String species;

    @Schema(description = "Pet age, must be >= 0", example = "4", nullable = true)
    @Min(value = 0, message = "age must be greater than or equal to 0")
    private Integer age;

    @Schema(description = "Owner name", example = "Giulia", nullable = true)
    private String ownerName;

    public PartialUpdatePetRequest() {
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
