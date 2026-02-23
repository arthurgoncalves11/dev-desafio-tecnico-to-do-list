package com.desafio.tecnico.arthur.dev.ottimizza.dto;

import jakarta.validation.constraints.NotBlank;

public record TagRequestDto(
        @NotBlank(message = "Name must not be blank") String name
) {
}
