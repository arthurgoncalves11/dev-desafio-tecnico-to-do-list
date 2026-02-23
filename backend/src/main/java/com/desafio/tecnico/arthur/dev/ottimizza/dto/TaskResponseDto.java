package com.desafio.tecnico.arthur.dev.ottimizza.dto;

import com.desafio.tecnico.arthur.dev.ottimizza.entity.Tag;
import lombok.Builder;

import java.time.Instant;
import java.util.Set;
import java.util.UUID;

@Builder
public record TaskResponseDto(
        UUID id,
        String name,
        Integer position,
        Instant createdAt,
        Instant dueDate,
        Boolean completed,
        Set<String> tags,
        UUID columnId
) {
}
