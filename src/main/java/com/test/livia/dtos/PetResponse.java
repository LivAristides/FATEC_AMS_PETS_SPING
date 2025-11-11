package com.test.livia.dtos;

import java.util.List;

public record PetResponse(
    Long id,
    String name,
    String especie,
    String raca,
    Integer idade,
    Double peso,
    List<OwnerResponse> owners // relação Many-to-Many
) {}
