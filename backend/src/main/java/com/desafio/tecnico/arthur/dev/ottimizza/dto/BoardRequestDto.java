package com.desafio.tecnico.arthur.dev.ottimizza.dto;

import jakarta.validation.constraints.NotBlank;

public record BoardRequestDto(@NotBlank(message = "Name must not be blank") String name) {
}
