package com.desafio.tecnico.arthur.dev.ottimizza.exception;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class EntityNotFoundByIdException extends RuntimeException {

    private final Object id;
    private final String entityName;

    public EntityNotFoundByIdException(Object id, String entityName) {
        super(entityName + " not found with id: " + id);
        this.id = id;
        this.entityName = entityName;
    }
}
