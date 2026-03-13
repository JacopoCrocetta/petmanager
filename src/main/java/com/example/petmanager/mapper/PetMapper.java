package com.example.petmanager.mapper;

import org.springframework.stereotype.Component;

import com.example.petmanager.dto.CreatePetRequest;
import com.example.petmanager.dto.PartialUpdatePetRequest;
import com.example.petmanager.dto.PetResponse;
import com.example.petmanager.dto.UpdatePetRequest;
import com.example.petmanager.model.Pet;

@Component
public class PetMapper {

    public Pet toEntity(CreatePetRequest request) {
        return new Pet(
                null,
                request.getName(),
                request.getSpecies(),
                request.getAge(),
                request.getOwnerName());
    }

    public void updateEntity(Pet pet, UpdatePetRequest request) {
        pet.setName(request.getName());
        pet.setSpecies(request.getSpecies());
        pet.setAge(request.getAge());
        pet.setOwnerName(request.getOwnerName());
    }

    public void partialUpdateEntity(Pet pet, PartialUpdatePetRequest request) {
        if (request.getName() != null) {
            pet.setName(request.getName());
        }
        if (request.getSpecies() != null) {
            pet.setSpecies(request.getSpecies());
        }
        if (request.getAge() != null) {
            pet.setAge(request.getAge());
        }
        if (request.getOwnerName() != null) {
            pet.setOwnerName(request.getOwnerName());
        }
    }

    public PetResponse toResponse(Pet pet) {
        return new PetResponse(
                pet.getId(),
                pet.getName(),
                pet.getSpecies(),
                pet.getAge(),
                pet.getOwnerName());
    }
}
