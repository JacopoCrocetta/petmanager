package com.example.petmanager.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Response body representing a pet")
public class PetResponse {

    @Schema(description = "Pet identifier", example = "1")
    private Long id;

    @Schema(description = "Pet name", example = "Milo")
    private String name;

    @Schema(description = "Pet species", example = "Dog")
    private String species;

    @Schema(description = "Pet age", example = "3", nullable = true)
    private Integer age;

    @Schema(description = "Owner name", example = "Luca", nullable = true)
    private String ownerName;

    public PetResponse() {
    }

    public PetResponse(Long id, String name, String species, Integer age, String ownerName) {
        this.id = id;
        this.name = name;
        this.species = species;
        this.age = age;
        this.ownerName = ownerName;
    }

    public Long getId() {
        return id;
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

    public void setId(Long id) {
        this.id = id;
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
