package com.desafio.tecnico.arthur.dev.ottimizza.dto;

import lombok.Builder;

import java.util.UUID;

@Builder
public record ColumnResponseDto(
        UUID id,
        String name,
        Integer position,
        UUID boardId
) {
}
