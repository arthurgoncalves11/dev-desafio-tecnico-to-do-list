package com.desafio.tecnico.arthur.dev.ottimizza.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record ColumnRequestDto(
        @NotBlank(message = "Name must not be blank") String name,
        @NotNull(message = "Position must not be null") @Min(value = 0, message = "Position must be zero or positive") Integer position,
        @NotNull(message = "BoardId must not be null") UUID boardId
) {
}
