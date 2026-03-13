package com.example.petmanager.service;

import java.util.List;

import com.example.petmanager.dto.CreatePetRequest;
import com.example.petmanager.dto.PartialUpdatePetRequest;
import com.example.petmanager.dto.PetResponse;
import com.example.petmanager.dto.UpdatePetRequest;

public interface PetService {
    PetResponse create(CreatePetRequest request);

    List<PetResponse> findAll(String species);

    PetResponse findById(Long id);

    PetResponse update(Long id, UpdatePetRequest request);

    PetResponse partialUpdate(Long id, PartialUpdatePetRequest request);

    void delete(Long id);
}
