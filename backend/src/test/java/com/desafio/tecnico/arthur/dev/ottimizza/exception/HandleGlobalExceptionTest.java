package com.desafio.tecnico.arthur.dev.ottimizza.exception;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Path;
import jakarta.validation.metadata.ConstraintDescriptor;
import org.junit.jupiter.api.Test;
import org.springframework.core.MethodParameter;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpInputMessage;

import static org.junit.jupiter.api.Assertions.*;

@SuppressWarnings("all")
class HandleGlobalExceptionTest {

    private final HandleGlobalException handler = new HandleGlobalException();

    @Test
    void handleNotFoundById() {
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setRequestURI("/test/id");

        EntityNotFoundByIdException ex = new EntityNotFoundByIdException(123, "Entity");

        ResponseEntity<ErroApi> response = handler.handleNotFoundException(ex, request);

        assertEquals(404, response.getStatusCode().value());
        ErroApi body = response.getBody();
        assertNotNull(body);
        assertEquals(404, body.status());
        assertEquals("Not Found", body.error());
        assertEquals(ex.getMessage(), body.message());
        assertEquals("/test/id", body.path());
        assertNotNull(body.errosField());
        assertEquals(1, body.errosField().size());
        assertEquals("id", body.errosField().get(0).field());
        assertEquals("123", body.errosField().get(0).content());
    }

    @Test
    void handleNotFoundByName() {
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setRequestURI("/test/name");

        EntityNotFoundByNameException ex = new EntityNotFoundByNameException("nome", "Entity");

        ResponseEntity<ErroApi> response = handler.handleNotFoundException(ex, request);

        assertEquals(404, response.getStatusCode().value());
        ErroApi body = response.getBody();
        assertNotNull(body);
        assertEquals(404, body.status());
        assertEquals("Not Found", body.error());
        assertEquals(ex.getMessage(), body.message());
        assertEquals("/test/name", body.path());
        assertNotNull(body.errosField());
        assertEquals(1, body.errosField().size());
        assertEquals("name", body.errosField().get(0).field());
        assertEquals("nome", body.errosField().get(0).content());
    }

    @Test
    void handleRequestInvalid() {
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setRequestURI("/test/body");

        HttpMessageNotReadableException ex =
                new HttpMessageNotReadableException("oops", new HttpInputMessage() {
                    @Override
                    public InputStream getBody() {
                        return new ByteArrayInputStream(new byte[0]);
                    }

                    @Override
                    public HttpHeaders getHeaders() {
                        return new HttpHeaders();
                    }
                });

        ResponseEntity<ErroApi> response = handler.handleRequestInvalid(ex, request);

        assertEquals(400, response.getStatusCode().value());
        ErroApi body = response.getBody();
        assertNotNull(body);
        assertEquals(400, body.status());
        assertEquals("Bad Request", body.error());
        assertEquals("Required request body is missing", body.message());
        assertEquals("/test/body", body.path());
        assertNotNull(body.errosField());
        assertEquals(0, body.errosField().size());
    }

    // Dummy method used to create a MethodParameter instance
    public static class DummyController {
        public void method(String param) {}
    }

    @Test
    void handleArgumentNotValidWithFieldErrors() throws NoSuchMethodException {
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setRequestURI("/test/validate");

        BeanPropertyBindingResult bindingResult = new BeanPropertyBindingResult(new Object(), "obj");
        bindingResult.addError(new FieldError("obj", "field1", "must not be null"));

        MethodParameter param = new MethodParameter(DummyController.class.getMethod("method", String.class), 0);
        MethodArgumentNotValidException ex = new MethodArgumentNotValidException(param, bindingResult);

        ResponseEntity<ErroApi> response = handler.handleArgumentNotValid(ex, request);

        assertEquals(400, response.getStatusCode().value());
        ErroApi body = response.getBody();
        assertNotNull(body);
        assertEquals(400, body.status());
        assertEquals("Bad Request", body.error());
        assertTrue(body.message().contains("Validation failed"));
        assertEquals("/test/validate", body.path());
        assertNotNull(body.errosField());
        assertEquals(1, body.errosField().size());
        assertEquals("field1", body.errosField().get(0).field());
        assertEquals("must not be null", body.errosField().get(0).content());
    }

    @Test
    void handleConstraintViolation() {
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setRequestURI("/test/constraint");

        ConstraintViolation<Object> violation = new ConstraintViolation<>() {
            @Override
            public String getMessage() { return "must be valid"; }
            @Override
            public String getMessageTemplate() { return null; }
            @Override
            public Object getRootBean() { return null; }
            @Override
            public Class<Object> getRootBeanClass() { return Object.class; }
            @Override
            public Object getLeafBean() { return null; }
            @Override
            public Object[] getExecutableParameters() { return new Object[0]; }
            @Override
            public Object getExecutableReturnValue() { return null; }
            @Override
            public Path getPropertyPath() {
                return new Path() {
                    @Override
                    public Iterator<Node> iterator() { return Collections.emptyIterator(); }
                    @Override
                    public String toString() { return "campo"; }
                };
            }
            @Override
            public Object getInvalidValue() { return null; }
            @Override
            public ConstraintDescriptor<?> getConstraintDescriptor() { return null; }
            @Override
            public <U> U unwrap(Class<U> type) { return null; }
        };

        ConstraintViolationException ex = new ConstraintViolationException(Set.of(violation));

        ResponseEntity<ErroApi> response = handler.handleConstraintViolation(ex, request);

        assertEquals(400, response.getStatusCode().value());
        ErroApi body = response.getBody();
        assertNotNull(body);
        assertEquals(400, body.status());
        assertEquals("Bad Request", body.error());
        assertTrue(body.message().contains("Constraint violations"));
        assertEquals("/test/constraint", body.path());
        assertNotNull(body.errosField());
        assertEquals(1, body.errosField().size());
        assertEquals("campo", body.errosField().get(0).field());
        assertEquals("must be valid", body.errosField().get(0).content());
    }
}