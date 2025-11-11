package com.test.livia.mappers;

import java.util.stream.Collectors;

import com.test.livia.dtos.OwnerRequest;
import com.test.livia.dtos.OwnerResponse;
import com.test.livia.dtos.PetResponse;
import com.test.livia.entities.Owner;

public class OwnerMapper {

    public static Owner toEntity(OwnerRequest request) {
        Owner owner = new Owner();
        owner.setName(request.name());
        owner.setPhone(request.phone());
        owner.setEmail(request.email());
        return owner;
    }

    public static OwnerResponse toDTO(Owner owner) {
        return new OwnerResponse(
            owner.getId(),
            owner.getName(),
            owner.getPhone(),
            owner.getEmail(),
            owner.getPets().stream()
                .map(p -> new PetResponse(
                    p.getId(),
                    p.getName(),
                    p.getEspecie(),
                    p.getRaca(),
                    p.getIdade(),
                    p.getPeso(),
                    null // evita recursão infinita (owners dentro de pets)
                ))
                .collect(Collectors.toList())
        );
    }
}
