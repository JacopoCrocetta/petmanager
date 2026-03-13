package com.example.petmanager.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Request body for fully updating a pet")
public class CreatePetRequest {
    @Schema(description = "Pet name", example = "Milo")
    @NotBlank(message = "name is required")
    private String name;

    @Schema(description = "Pet species", example = "Dog")
    @NotBlank(message = "species is required")
    private String species;

    @Schema(description = "Pet age, must be >= 0", example = "3", nullable = true)
    @Min(value = 0, message = "age must be greater than or equal to 0")
    private Integer age;

    @Schema(description = "Owner name", example = "Luca", nullable = true)
    private String ownerName;

    public CreatePetRequest() {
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
