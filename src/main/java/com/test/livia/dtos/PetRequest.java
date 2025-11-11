package com.test.livia.dtos;

import java.util.List;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record PetRequest(

    @NotBlank(message = "Nome é obrigatório")
    @Size(min = 2, max = 100, message = "Nome deve ter entre 2 e 100 caracteres")
    String name,

    @NotBlank(message = "Espécie é obrigatória")
    String especie,

    @NotBlank(message = "Raça é obrigatória")
    String raca,

    @NotNull(message = "Idade é obrigatória")
    @Min(value = 0, message = "Idade deve ser maior ou igual a 0")
    Integer idade,

    @NotNull(message = "Peso é obrigatório")
    @Min(value = 0, message = "Peso deve ser maior ou igual a 0")
    Double peso,

    // IDs dos donos associados
    List<Long> ownerIds
) {}
