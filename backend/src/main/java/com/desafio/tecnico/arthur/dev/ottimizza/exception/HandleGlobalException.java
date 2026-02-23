package com.desafio.tecnico.arthur.dev.ottimizza.exception;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.List;

@ControllerAdvice
public class HandleGlobalException {

    @ExceptionHandler(EntityNotFoundByIdException.class)
    public ResponseEntity<ErroApi> handleNotFoundException(EntityNotFoundByIdException ex, HttpServletRequest request) {
        ErroApi.ErroCampo errosField = new ErroApi.ErroCampo("id", String.valueOf(ex.getId()));
        ErroApi erroAPI = new ErroApi(
                java.time.Instant.now(),
                404,
                "Not Found",
                ex.getMessage(),
                request.getRequestURI(),
                List.of(errosField)
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erroAPI);
    }

    @ExceptionHandler(EntityNotFoundByNameException.class)
    public ResponseEntity<ErroApi> handleNotFoundException(EntityNotFoundByNameException ex, HttpServletRequest request) {
        ErroApi.ErroCampo errosField = new ErroApi.ErroCampo("name", String.valueOf(ex.getName()));
        ErroApi erroAPI = new ErroApi(
                java.time.Instant.now(),
                404,
                "Not Found",
                ex.getMessage(),
                request.getRequestURI(),
                List.of(errosField)
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erroAPI);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErroApi> handleRequestInvalid(HttpMessageNotReadableException ex, HttpServletRequest request) {
        ErroApi erroAPI = new ErroApi(
                java.time.Instant.now(),
                400,
                "Bad Request",
                "Required request body is missing",
                request.getRequestURI(),
                List.of()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erroAPI);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroApi> handleArgumentNotValid(MethodArgumentNotValidException ex, HttpServletRequest request) {
         List<ErroApi.ErroCampo> errosField = ex.getBindingResult().getFieldErrors().stream()
                .map(fieldError -> new ErroApi.ErroCampo(fieldError.getField(), fieldError.getDefaultMessage()))
                .toList();

        String message = String.format("Validation failed for %d field(s)", errosField.size());

        ErroApi erroAPI = new ErroApi(
                java.time.Instant.now(),
                400,
                "Bad Request",
                message,
                request.getRequestURI(),
                errosField
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erroAPI);
    }


    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErroApi> handleConstraintViolation(ConstraintViolationException ex, HttpServletRequest request) {
        List<ErroApi.ErroCampo> errosField = ex.getConstraintViolations().stream()
                .map(v -> new ErroApi.ErroCampo(v.getPropertyPath().toString(), v.getMessage()))
                .toList();

        String message = String.format("Constraint violations for %d field(s)", errosField.size());

        ErroApi erroAPI = new ErroApi(
                java.time.Instant.now(),
                400,
                "Bad Request",
                message,
                request.getRequestURI(),
                errosField
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erroAPI);
    }

}
