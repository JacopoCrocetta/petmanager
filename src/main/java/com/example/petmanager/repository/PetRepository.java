package com.example.petmanager.repository;

import java.util.List;
import java.util.Optional;

import com.example.petmanager.model.Pet;

public interface PetRepository {

    Pet save(Pet pet);

    List<Pet> findAll();

    List<Pet> findBySpecies(String species);

    Optional<Pet> findById(Long id);

    boolean existsById(Long id);

    void deleteById(Long id);
}
