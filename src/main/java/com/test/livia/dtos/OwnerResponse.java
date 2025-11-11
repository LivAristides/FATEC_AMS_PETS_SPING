package com.test.livia.dtos;

import java.util.List;

public record OwnerResponse(
    Long id,
    String name,
    String phone,
    String email,
    List<PetResponse> pets // relação Many-to-Many
) {}
