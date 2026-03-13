package com.example.petmanager.repository;

import org.springframework.stereotype.Repository;

import com.example.petmanager.model.Pet;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryPetRepository implements PetRepository {

    private final ConcurrentHashMap<Long, Pet> storage = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(0);

    @Override
    public Pet save(Pet pet) {
        if (pet.getId() == null) {
            pet.setId(sequence.incrementAndGet());
        }
        storage.put(pet.getId(), pet);
        return pet;
    }

    @Override
    public List<Pet> findAll() {
        return storage.values()
                .stream()
                .sorted(Comparator.comparing(Pet::getId))
                .toList();
    }

    @Override
    public List<Pet> findBySpecies(String species) {
        String normalizedSpecies = species.toLowerCase(Locale.ROOT);

        return storage.values()
                .stream()
                .filter(pet -> pet.getSpecies() != null
                        && pet.getSpecies().toLowerCase(Locale.ROOT).equals(normalizedSpecies))
                .sorted(Comparator.comparing(Pet::getId))
                .toList();
    }

    @Override
    public Optional<Pet> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public boolean existsById(Long id) {
        return storage.containsKey(id);
    }

    @Override
    public void deleteById(Long id) {
        storage.remove(id);
    }
}
