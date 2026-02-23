package com.desafio.tecnico.arthur.dev.ottimizza.dto;

import lombok.Builder;

import java.util.UUID;

@Builder
public record BoardResponseDto(UUID id, String name) {
}
