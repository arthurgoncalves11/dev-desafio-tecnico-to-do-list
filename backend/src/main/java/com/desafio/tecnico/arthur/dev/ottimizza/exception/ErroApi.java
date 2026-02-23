package com.desafio.tecnico.arthur.dev.ottimizza.exception;

import java.time.Instant;
import java.util.List;

public record ErroApi(
        Instant timestamp,
        Integer status,
        String error,
        String message,
        String path,
        List<ErroCampo> errosField
) {
    public record ErroCampo(
            String field,
            String content
    ) {}
}
