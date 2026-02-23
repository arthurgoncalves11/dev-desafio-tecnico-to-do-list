package com.desafio.tecnico.arthur.dev.ottimizza.controller;

import com.desafio.tecnico.arthur.dev.ottimizza.dto.BoardRequestDto;
import com.desafio.tecnico.arthur.dev.ottimizza.dto.BoardResponseDto;
import com.desafio.tecnico.arthur.dev.ottimizza.service.BoardService;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class BoardControllerTest {

    @Test
    void findAll_returnsList() {
        BoardResponseDto dto = new BoardResponseDto(UUID.randomUUID(), "b");

        BoardService stubService = new BoardService(null, null) {
            @Override
            public List<BoardResponseDto> findAll() {
                return List.of(dto);
            }
        };

        BoardController controller = new BoardController(stubService);

        ResponseEntity<List<BoardResponseDto>> response = controller.findAll();

        assertNotNull(response);
        assertEquals(200, response.getStatusCode().value());
        List<BoardResponseDto> result = response.getBody();
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(dto, result.get(0));
    }

    @Test
    void create_returnsCreatedDto() {
        BoardRequestDto req = new BoardRequestDto("name");
        BoardResponseDto created = new BoardResponseDto(UUID.randomUUID(), "name");

        BoardService stubService = new BoardService(null, null) {
            @Override
            public BoardResponseDto create(BoardRequestDto boardRequestDto) {
                assertEquals(req, boardRequestDto);
                return created;
            }
        };

        BoardController controller = new BoardController(stubService);

        ResponseEntity<BoardResponseDto> response = controller.create(req);

        assertNotNull(response);
        assertEquals(201, response.getStatusCode().value());
        BoardResponseDto result = response.getBody();
        assertEquals(created, result);
    }

    @Test
    void update_returnsUpdatedDto() {
        String id = UUID.randomUUID().toString();
        BoardRequestDto req = new BoardRequestDto("newName");
        BoardResponseDto updated = new BoardResponseDto(UUID.fromString(id), "newName");

        BoardService stubService = new BoardService(null, null) {
            @Override
            public BoardResponseDto update(String idStr, BoardRequestDto boardRequestDto) {
                assertEquals(id, idStr);
                assertEquals(req, boardRequestDto);
                return updated;
            }
        };

        BoardController controller = new BoardController(stubService);

        ResponseEntity<BoardResponseDto> response = controller.update(id, req);

        assertNotNull(response);
        assertEquals(200, response.getStatusCode().value());
        BoardResponseDto result = response.getBody();

        assertEquals(updated, result);
    }

    @Test
    void getById_returnsDto() {
        String id = UUID.randomUUID().toString();
        BoardResponseDto dto = new BoardResponseDto(UUID.fromString(id), "b");

        BoardService stubService = new BoardService(null, null) {
            @Override
            public BoardResponseDto findById(String idStr) {
                assertEquals(id, idStr);
                return dto;
            }
        };

        BoardController controller = new BoardController(stubService);

        ResponseEntity<BoardResponseDto> response = controller.getById(id);

        assertNotNull(response);
        assertEquals(200, response.getStatusCode().value());
        BoardResponseDto result = response.getBody();

        assertEquals(dto, result);
    }

    @Test
    void delete_returnsOkBody() {
        String id = UUID.randomUUID().toString();
        final List<String> deleted = new ArrayList<>();

        BoardService stubService = new BoardService(null, null) {
            @Override
            public void delete(String idStr) {
                deleted.add(idStr);
            }
        };

        BoardController controller = new BoardController(stubService);

        ResponseEntity<Map<String, String>> response = controller.delete(id);

        assertEquals(200, response.getStatusCode().value());
        assertNotNull(response.getBody());
        assertEquals("ok", response.getBody().get("status"));
        assertEquals(1, deleted.size());
        assertEquals(id, deleted.get(0));
    }

}