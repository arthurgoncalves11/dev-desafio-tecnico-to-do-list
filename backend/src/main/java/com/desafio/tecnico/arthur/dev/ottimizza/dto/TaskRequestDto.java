package com.desafio.tecnico.arthur.dev.ottimizza.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import org.hibernate.validator.constraints.UUID;

import java.time.Instant;
import java.util.Set;

@Builder
public record TaskRequestDto(
        @NotBlank(message = "Name must not be blank") String name,
        @NotNull(message = "Position must not be null")
        @Min(value = 0, message = "Position must be zero or positive") Integer position,
        @NotNull(message = "CreatedAt must not be null") Instant createdAt,
        @NotNull(message = "DueDate must not be null") Instant dueDate,
        @NotNull(message = "Completed must not be null") Boolean completed,
        @NotNull(message = "Tags must not be null") Set<String> tags,
        @NotNull(message = "ColumnId must not be null") @UUID String columnId
        ) {
}
