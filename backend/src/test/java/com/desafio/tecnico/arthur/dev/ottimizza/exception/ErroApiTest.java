package com.desafio.tecnico.arthur.dev.ottimizza.exception;

import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ErroApiTest {

    @Test
    void shouldCreateErroApiAndAccessFields() {
        Instant now = Instant.now();
        ErroApi.ErroCampo campo1 = new ErroApi.ErroCampo("field1", "content1");
        ErroApi.ErroCampo campo2 = new ErroApi.ErroCampo("field2", "content2");
        List<ErroApi.ErroCampo> campos = List.of(campo1, campo2);

        ErroApi erro = new ErroApi(now, 400, "Bad Request", "Invalid input", "/api/test", campos);

        assertEquals(now, erro.timestamp());
        assertEquals(400, erro.status());
        assertEquals("Bad Request", erro.error());
        assertEquals("Invalid input", erro.message());
        assertEquals("/api/test", erro.path());
        assertEquals(campos, erro.errosField());

        assertEquals(2, erro.errosField().size());
        assertEquals("field1", erro.errosField().get(0).field());
        assertEquals("content2", erro.errosField().get(1).content());
    }

    @Test
    void erroCampoEqualityAndToString() {
        ErroApi.ErroCampo a = new ErroApi.ErroCampo("f", "c");
        ErroApi.ErroCampo b = new ErroApi.ErroCampo("f", "c");

        assertEquals(a, b, "ErroCampo records with same values should be equal");
        assertEquals("f", a.field());
        assertEquals("c", a.content());
        assertTrue(a.toString().contains("f"));
        assertTrue(a.toString().contains("c"));
    }

    @Test
    void acceptsNullFields() {
        ErroApi erro = new ErroApi(Instant.EPOCH, 500, null, null, null, null);

        assertEquals(Instant.EPOCH, erro.timestamp());
        assertEquals(500, erro.status());
        assertNull(erro.error());
        assertNull(erro.message());
        assertNull(erro.path());
        assertNull(erro.errosField());
    }
}