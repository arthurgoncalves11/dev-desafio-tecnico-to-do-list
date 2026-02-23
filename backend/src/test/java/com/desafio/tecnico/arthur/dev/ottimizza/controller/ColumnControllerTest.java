package com.desafio.tecnico.arthur.dev.ottimizza.controller;

import com.desafio.tecnico.arthur.dev.ottimizza.dto.ColumnRequestDto;
import com.desafio.tecnico.arthur.dev.ottimizza.dto.ColumnResponseDto;
import com.desafio.tecnico.arthur.dev.ottimizza.service.ColumnService;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class ColumnControllerTest {

    @Test
    void findAllByBoardId_returnsList() {
        UUID boardId = UUID.randomUUID();
        ColumnResponseDto dto = new ColumnResponseDto(UUID.randomUUID(), "col", 0, boardId);

        ColumnService stubService = new ColumnService(null, null, null) {
            @Override
            public List<ColumnResponseDto> findAllByBoardId(String boardIdStr) {
                assertEquals(boardId.toString(), boardIdStr);
                return List.of(dto);
            }
        };

        ColumnController controller = new ColumnController(stubService);

        ResponseEntity<List<ColumnResponseDto>> response = controller.findAllByBoardId(boardId.toString());

        assertNotNull(response);
        assertEquals(200, response.getStatusCode().value());
        List<ColumnResponseDto> result = response.getBody();
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(dto, result.get(0));
    }

    @Test
    void create_returnsCreatedDto() {
        UUID boardId = UUID.randomUUID();
        ColumnRequestDto req = new ColumnRequestDto("name", 1, boardId);
        ColumnResponseDto created = new ColumnResponseDto(UUID.randomUUID(), "name", 1, boardId);

        ColumnService stubService = new ColumnService(null, null, null) {
            @Override
            public ColumnResponseDto crete(ColumnRequestDto columnRequestDto) {
                assertEquals(req, columnRequestDto);
                return created;
            }
        };

        ColumnController controller = new ColumnController(stubService);

        ResponseEntity<ColumnResponseDto> response = controller.create(req);

        assertNotNull(response);
        assertEquals(201, response.getStatusCode().value());
        ColumnResponseDto result = response.getBody();
        assertEquals(created, result);
    }

    @Test
    void update_returnsUpdatedDto() {
        String id = UUID.randomUUID().toString();
        UUID boardId = UUID.randomUUID();
        ColumnRequestDto req = new ColumnRequestDto("newName", 2, boardId);
        ColumnResponseDto updated = new ColumnResponseDto(UUID.fromString(id), "newName", 2, boardId);

        ColumnService stubService = new ColumnService(null, null, null) {
            @Override
            public ColumnResponseDto update(String idStr, ColumnRequestDto columnRequestDto) {
                assertEquals(id, idStr);
                assertEquals(req, columnRequestDto);
                return updated;
            }
        };

        ColumnController controller = new ColumnController(stubService);

        ResponseEntity<ColumnResponseDto> response = controller.update(id, req);

        assertNotNull(response);
        assertEquals(200, response.getStatusCode().value());
        ColumnResponseDto result = response.getBody();

        assertEquals(updated, result);
    }

    @Test
    void getById_returnsDto() {
        String id = UUID.randomUUID().toString();
        ColumnResponseDto dto = new ColumnResponseDto(UUID.fromString(id), "col", 0, UUID.randomUUID());

        ColumnService stubService = new ColumnService(null, null, null) {
            @Override
            public ColumnResponseDto getColumnById(String idStr) {
                assertEquals(id, idStr);
                return dto;
            }
        };

        ColumnController controller = new ColumnController(stubService);

        ResponseEntity<ColumnResponseDto> response = controller.getById(id);

        assertNotNull(response);
        assertEquals(200, response.getStatusCode().value());
        ColumnResponseDto result = response.getBody();

        assertEquals(dto, result);
    }

    @Test
    void delete_returnsOkBody() {
        String id = UUID.randomUUID().toString();
        final List<String> deleted = new ArrayList<>();

        ColumnService stubService = new ColumnService(null, null, null) {
            @Override
            public void delete(String idStr) {
                deleted.add(idStr);
            }
        };

        ColumnController controller = new ColumnController(stubService);

        ResponseEntity<Map<String, String>> response = controller.delete(id);

        assertEquals(200, response.getStatusCode().value());
        assertNotNull(response.getBody());
        assertEquals("ok", response.getBody().get("status"));
        assertEquals(1, deleted.size());
        assertEquals(id, deleted.get(0));
    }

}