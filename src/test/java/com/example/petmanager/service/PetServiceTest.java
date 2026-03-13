package com.example.petmanager.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.petmanager.dto.CreatePetRequest;
import com.example.petmanager.dto.PartialUpdatePetRequest;
import com.example.petmanager.dto.PetResponse;
import com.example.petmanager.dto.UpdatePetRequest;
import com.example.petmanager.exception.PetNotFoundException;
import com.example.petmanager.mapper.PetMapper;
import com.example.petmanager.repository.InMemoryPetRepository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;

@SpringBootTest
public class PetServiceTest {

    @Autowired
    private PetService petService;

    @Test
    void testServiceIsAutowired() {
        assertNotNull(petService);
    }

    @BeforeEach
    void setUp() {
        petService = new PetServiceImpl(new InMemoryPetRepository(), new PetMapper());
    }

    @Test
    void shouldCreatePet() {
        CreatePetRequest request = new CreatePetRequest();
        request.setName("Milo");
        request.setSpecies("Dog");
        request.setAge(3);
        request.setOwnerName("Luca");

        PetResponse response = petService.create(request);

        assertNotNull(response.getId());
        assertEquals("Milo", response.getName());
        assertEquals("Dog", response.getSpecies());
        assertEquals(3, response.getAge());
        assertEquals("Luca", response.getOwnerName());
    }

    @Test
    void shouldReturnAllPets() {
        CreatePetRequest first = new CreatePetRequest();
        first.setName("Milo");
        first.setSpecies("Dog");

        CreatePetRequest second = new CreatePetRequest();
        second.setName("Luna");
        second.setSpecies("Cat");

        petService.create(first);
        petService.create(second);

        List<PetResponse> pets = petService.findAll(null);

        assertEquals(2, pets.size());
    }

    @Test
    void shouldFilterBySpecies() {
        CreatePetRequest first = new CreatePetRequest();
        first.setName("Milo");
        first.setSpecies("Dog");

        CreatePetRequest second = new CreatePetRequest();
        second.setName("Luna");
        second.setSpecies("Cat");

        petService.create(first);
        petService.create(second);

        List<PetResponse> dogs = petService.findAll("Dog");

        assertEquals(1, dogs.size());
        assertEquals("Dog", dogs.get(0).getSpecies());
    }

    @Test
    void shouldFindPetById() {
        CreatePetRequest request = new CreatePetRequest();
        request.setName("Milo");
        request.setSpecies("Dog");

        PetResponse created = petService.create(request);
        PetResponse found = petService.findById(created.getId());

        assertEquals(created.getId(), found.getId());
        assertEquals("Milo", found.getName());
    }

    @Test
    void shouldUpdatePet() {
        CreatePetRequest createRequest = new CreatePetRequest();
        createRequest.setName("Milo");
        createRequest.setSpecies("Dog");

        PetResponse created = petService.create(createRequest);

        UpdatePetRequest updateRequest = new UpdatePetRequest();
        updateRequest.setName("Milo Updated");
        updateRequest.setSpecies("Dog");
        updateRequest.setAge(5);
        updateRequest.setOwnerName("Marco");

        PetResponse updated = petService.update(created.getId(), updateRequest);

        assertEquals("Milo Updated", updated.getName());
        assertEquals(5, updated.getAge());
        assertEquals("Marco", updated.getOwnerName());
    }

    @Test
    void shouldPartiallyUpdatePet() {
        CreatePetRequest createRequest = new CreatePetRequest();
        createRequest.setName("Milo");
        createRequest.setSpecies("Dog");
        createRequest.setAge(2);

        PetResponse created = petService.create(createRequest);

        PartialUpdatePetRequest patchRequest = new PartialUpdatePetRequest();
        patchRequest.setOwnerName("Giulia");

        PetResponse updated = petService.partialUpdate(created.getId(), patchRequest);

        assertEquals("Milo", updated.getName());
        assertEquals("Dog", updated.getSpecies());
        assertEquals(2, updated.getAge());
        assertEquals("Giulia", updated.getOwnerName());
    }

    @Test
    void shouldDeletePet() {
        CreatePetRequest request = new CreatePetRequest();
        request.setName("Milo");
        request.setSpecies("Dog");

        PetResponse created = petService.create(request);
        petService.delete(created.getId());

        assertThrows(PetNotFoundException.class, () -> petService.findById(created.getId()));
    }

    @Test
    void shouldThrowWhenPetNotFound() {
        assertThrows(PetNotFoundException.class, () -> petService.findById(999L));
    }
}
