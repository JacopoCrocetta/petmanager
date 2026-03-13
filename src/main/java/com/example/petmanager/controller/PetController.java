package com.example.petmanager.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.petmanager.dto.CreatePetRequest;
import com.example.petmanager.dto.PartialUpdatePetRequest;
import com.example.petmanager.dto.PetResponse;
import com.example.petmanager.dto.UpdatePetRequest;
import com.example.petmanager.service.PetService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/pets")
public class PetController {
    private final PetService petService;

    public PetController(PetService petService) {
        this.petService = petService;
    }

    @Operation(summary = "Create a new pet")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Pet created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request body")
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PetResponse create(@Valid @RequestBody CreatePetRequest request) {
        return petService.create(request);
    }

    @Operation(summary = "Get all pets", description = "Returns all pets, optionally filtered by species")
    @ApiResponse(responseCode = "200", description = "Pets retrieved successfully")
    @GetMapping
    public List<PetResponse> findAll(
            @Parameter(description = "Optional species filter") @RequestParam(required = false) String species) {
        return petService.findAll(species);
    }

    @Operation(summary = "Get pet by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Pet found"),
            @ApiResponse(responseCode = "404", description = "Pet not found")
    })
    @GetMapping("/{id}")
    public PetResponse findById(@PathVariable Long id) {
        return petService.findById(id);
    }

    @Operation(summary = "Update an existing pet")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Pet updated successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request body"),
            @ApiResponse(responseCode = "404", description = "Pet not found")
    })
    @PutMapping("/{id}")
    public PetResponse update(@PathVariable Long id, @Valid @RequestBody UpdatePetRequest request) {
        return petService.update(id, request);
    }

    @Operation(summary = "Partially update an existing pet")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Pet updated successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request body"),
            @ApiResponse(responseCode = "404", description = "Pet not found")
    })
    @PatchMapping("/{id}")
    public PetResponse partialUpdate(@PathVariable Long id,
            @Valid @RequestBody PartialUpdatePetRequest request) {
        return petService.partialUpdate(id, request);
    }

    @Operation(summary = "Delete a pet by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Pet deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Pet not found")
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        petService.delete(id);
    }
}
