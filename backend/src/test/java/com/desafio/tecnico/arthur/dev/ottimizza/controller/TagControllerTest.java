package com.desafio.tecnico.arthur.dev.ottimizza.controller;

import com.desafio.tecnico.arthur.dev.ottimizza.dto.TagRequestDto;
import com.desafio.tecnico.arthur.dev.ottimizza.dto.TagResponseDto;
import com.desafio.tecnico.arthur.dev.ottimizza.service.TagService;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class TagControllerTest {

    @Test
    void findAll_returnsList() {
        TagResponseDto dto = new TagResponseDto(UUID.randomUUID(), "t");

        TagService stubService = new TagService(null, null) {
            @Override
            public List<TagResponseDto> findAll() {
                return List.of(dto);
            }
        };

        TagController controller = new TagController(stubService);

        List<TagResponseDto> result = controller.findAll();

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(dto, result.get(0));
    }

    @Test
    void create_returnsCreatedDto() {
        TagRequestDto req = new TagRequestDto("name");
        TagResponseDto created = new TagResponseDto(UUID.randomUUID(), "name");

        TagService stubService = new TagService(null, null) {
            @Override
            public TagResponseDto create(TagRequestDto requestDto) {
                assertEquals(req, requestDto);
                return created;
            }
        };

        TagController controller = new TagController(stubService);

        TagResponseDto result = controller.create(req);

        assertEquals(created, result);
    }

    @Test
    void update_returnsUpdatedDto() {
        String id = UUID.randomUUID().toString();
        TagRequestDto req = new TagRequestDto("newName");
        TagResponseDto updated = new TagResponseDto(UUID.fromString(id), "newName");

        TagService stubService = new TagService(null, null) {
            @Override
            public TagResponseDto update(String idStr, TagRequestDto requestDto) {
                assertEquals(id, idStr);
                assertEquals(req, requestDto);
                return updated;
            }
        };

        TagController controller = new TagController(stubService);

        TagResponseDto result = controller.update(id, req);

        assertEquals(updated, result);
    }

    @Test
    void findById_returnsDto() {
        String id = UUID.randomUUID().toString();
        TagResponseDto dto = new TagResponseDto(UUID.fromString(id), "t");

        TagService stubService = new TagService(null, null) {
            @Override
            public TagResponseDto findById(String idStr) {
                assertEquals(id, idStr);
                return dto;
            }
        };

        TagController controller = new TagController(stubService);

        TagResponseDto result = controller.findById(id);

        assertEquals(dto, result);
    }

    @Test
    void delete_returnsOkBody() {
        String id = UUID.randomUUID().toString();
        final List<String> deleted = new ArrayList<>();

        TagService stubService = new TagService(null, null) {
            @Override
            public void delete(String idStr) {
                deleted.add(idStr);
            }
        };

        TagController controller = new TagController(stubService);

        ResponseEntity<Map<String, String>> response = controller.delete(id);

        assertEquals(200, response.getStatusCode().value());
        assertNotNull(response.getBody());
        assertEquals("ok", response.getBody().get("status"));
        assertEquals(1, deleted.size());
        assertEquals(id, deleted.get(0));
    }

}