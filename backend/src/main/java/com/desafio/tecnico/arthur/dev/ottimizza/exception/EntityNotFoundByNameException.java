package com.desafio.tecnico.arthur.dev.ottimizza.exception;

import lombok.Getter;

@Getter
public class EntityNotFoundByNameException extends RuntimeException {

    private final Object name;
    private final String entityName;

    public EntityNotFoundByNameException(Object name, String entityName) {
        super(entityName + " not found with name: " + name);
        this.name = name;
        this.entityName = entityName;
    }
}
