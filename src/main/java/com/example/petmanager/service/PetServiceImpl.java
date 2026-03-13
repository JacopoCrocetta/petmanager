package com.example.petmanager.service;

import org.springframework.stereotype.Service;

import com.example.petmanager.dto.CreatePetRequest;
import com.example.petmanager.dto.PartialUpdatePetRequest;
import com.example.petmanager.dto.PetResponse;
import com.example.petmanager.dto.UpdatePetRequest;
import com.example.petmanager.exception.PetNotFoundException;
import com.example.petmanager.mapper.PetMapper;
import com.example.petmanager.model.Pet;
import com.example.petmanager.repository.PetRepository;

import java.util.List;

@Service
public class PetServiceImpl implements PetService {

    private final PetRepository petRepository;
    private final PetMapper petMapper;

    public PetServiceImpl(PetRepository petRepository, PetMapper petMapper) {
        this.petRepository = petRepository;
        this.petMapper = petMapper;
    }

    @Override
    public PetResponse create(CreatePetRequest request) {
        Pet pet = petMapper.toEntity(request);
        Pet savedPet = petRepository.save(pet);
        return petMapper.toResponse(savedPet);
    }

    @Override
    public List<PetResponse> findAll(String species) {
        List<Pet> pets = (species == null || species.isBlank())
                ? petRepository.findAll()
                : petRepository.findBySpecies(species);

        return pets.stream()
                .map(petMapper::toResponse)
                .toList();
    }

    @Override
    public PetResponse findById(Long id) {
        Pet pet = petRepository.findById(id)
                .orElseThrow(() -> new PetNotFoundException(id));
        return petMapper.toResponse(pet);
    }

    @Override
    public PetResponse update(Long id, UpdatePetRequest request) {
        Pet pet = petRepository.findById(id)
                .orElseThrow(() -> new PetNotFoundException(id));

        petMapper.updateEntity(pet, request);
        Pet updatedPet = petRepository.save(pet);

        return petMapper.toResponse(updatedPet);
    }

    @Override
    public PetResponse partialUpdate(Long id, PartialUpdatePetRequest request) {
        Pet pet = petRepository.findById(id)
                .orElseThrow(() -> new PetNotFoundException(id));

        petMapper.partialUpdateEntity(pet, request);

        if (pet.getName() == null || pet.getName().isBlank()) {
            throw new IllegalArgumentException("name cannot be blank");
        }

        if (pet.getSpecies() == null || pet.getSpecies().isBlank()) {
            throw new IllegalArgumentException("species cannot be blank");
        }

        Pet updatedPet = petRepository.save(pet);
        return petMapper.toResponse(updatedPet);
    }

    @Override
    public void delete(Long id) {
        if (!petRepository.existsById(id)) {
            throw new PetNotFoundException(id);
        }
        petRepository.deleteById(id);
    }
}
