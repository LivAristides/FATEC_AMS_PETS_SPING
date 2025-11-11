package com.test.livia.mappers;

import java.util.stream.Collectors;

import com.test.livia.dtos.OwnerResponse;
import com.test.livia.dtos.PetRequest;
import com.test.livia.dtos.PetResponse;
import com.test.livia.entities.Pet;

public class PetMapper {

    public static Pet toEntity(PetRequest request) {
        Pet pet = new Pet();
        pet.setName(request.name());
        pet.setEspecie(request.especie());
        pet.setRaca(request.raca());
        pet.setIdade(request.idade());
        pet.setPeso(request.peso());
        return pet;
    }

    public static PetResponse toDTO(Pet pet) {
        return new PetResponse(
            pet.getId(),
            pet.getName(),
            pet.getEspecie(),
            pet.getRaca(),
            pet.getIdade(),
            pet.getPeso(),
            pet.getOwners().stream()
                .map(o -> new OwnerResponse(
                    o.getId(),
                    o.getName(),
                    o.getPhone(),
                    o.getEmail(),
                    null // evita recursão infinita (pets dentro de owners)
                ))
                .collect(Collectors.toList())
        );
    }
}
