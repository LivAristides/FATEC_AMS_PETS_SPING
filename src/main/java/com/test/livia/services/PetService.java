package com.test.livia.services;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.test.livia.dtos.PetRequest;
import com.test.livia.dtos.PetResponse;
import com.test.livia.entities.Owner;
import com.test.livia.entities.Pet;
import com.test.livia.mappers.PetMapper;
import com.test.livia.repositories.OwnerRepository;
import com.test.livia.repositories.PetRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class PetService {

    @Autowired
    private PetRepository petRepository;

    @Autowired
    private OwnerRepository ownerRepository;

    public List<PetResponse> getAllPets() {
        return petRepository.findAll()
                .stream()
                .map(PetMapper::toDTO)
                .toList();
    }

    public PetResponse getPetById(long id) {
        return petRepository.findById(id)
                .map(PetMapper::toDTO)
                .orElseThrow(() -> new EntityNotFoundException("Pet não encontrado"));
    }

    public void deletePet(long id) {
        if (petRepository.existsById(id)) {
            petRepository.deleteById(id);
        } else {
            throw new EntityNotFoundException("Pet não existe");
        }
    }

    public PetResponse createPet(PetRequest request) {
        Pet pet = PetMapper.toEntity(request);

        if (request.ownerIds() != null && !request.ownerIds().isEmpty()) {
            Set<Owner> owners = new HashSet<>();
            for (Long ownerId : request.ownerIds()) {
                Owner owner = ownerRepository.findById(ownerId)
                        .orElseThrow(() -> new EntityNotFoundException("Dono não encontrado: " + ownerId));
                owners.add(owner);
            }
            pet.setOwners(owners);
        }

        Pet savedPet = petRepository.save(pet);
        return PetMapper.toDTO(savedPet);
    }
}
