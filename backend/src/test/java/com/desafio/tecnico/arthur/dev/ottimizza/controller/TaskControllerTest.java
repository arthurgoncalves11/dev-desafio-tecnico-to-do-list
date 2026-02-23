package com.desafio.tecnico.arthur.dev.ottimizza.controller;

import com.desafio.tecnico.arthur.dev.ottimizza.dto.TaskRequestDto;
import com.desafio.tecnico.arthur.dev.ottimizza.dto.TaskResponseDto;
import com.desafio.tecnico.arthur.dev.ottimizza.service.TaskService;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import java.time.Instant;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class TaskControllerTest {

    @Test
    void findAllByColumnId_returnsList() {
        UUID columnId = UUID.randomUUID();
        TaskResponseDto dto = new TaskResponseDto(UUID.randomUUID(), "task", 0, Instant.EPOCH, Instant.EPOCH, false, Set.of("t"), columnId);

        TaskService stubService = new TaskService(null, null, null, null) {
            @Override
            public List<TaskResponseDto> findAllByColumnId(String columnIdStr) {
                assertEquals(columnId.toString(), columnIdStr);
                return List.of(dto);
            }
        };

        TaskController controller = new TaskController(stubService);

        List<TaskResponseDto> result = controller.findAllByColumnId(columnId.toString());

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(dto, result.get(0));
    }

    @Test
    void create_returnsCreatedDto() {
        UUID columnId = UUID.randomUUID();
        TaskRequestDto req = new TaskRequestDto("name", 1, Instant.EPOCH, Instant.EPOCH, false, Set.of("t"), columnId.toString());
        TaskResponseDto created = new TaskResponseDto(UUID.randomUUID(), "name", 1, Instant.EPOCH, Instant.EPOCH, false, Set.of("t"), columnId);

        TaskService stubService = new TaskService(null, null, null, null) {
            @Override
            public TaskResponseDto create(String columnIdStr, TaskRequestDto taskRequestDto) {
                assertEquals(columnId.toString(), columnIdStr);
                assertEquals(req, taskRequestDto);
                return created;
            }
        };

        TaskController controller = new TaskController(stubService);

        TaskResponseDto result = controller.create(columnId.toString(), req);

        assertEquals(created, result);
    }

    @Test
    void update_returnsUpdatedDto() {
        String id = UUID.randomUUID().toString();
        UUID columnId = UUID.randomUUID();
        TaskRequestDto req = new TaskRequestDto("name2", 2, Instant.EPOCH, Instant.EPOCH, true, Set.of("x"), columnId.toString());
        TaskResponseDto updated = new TaskResponseDto(UUID.fromString(id), "name2", 2, Instant.EPOCH, Instant.EPOCH, true, Set.of("x"), columnId);

        TaskService stubService = new TaskService(null, null, null, null) {
            @Override
            public TaskResponseDto update(String idStr, TaskRequestDto taskRequestDto) {
                assertEquals(id, idStr);
                assertEquals(req, taskRequestDto);
                return updated;
            }
        };

        TaskController controller = new TaskController(stubService);

        TaskResponseDto result = controller.update(id, req);

        assertEquals(updated, result);
    }

    @Test
    void findById_returnsDto() {
        String id = UUID.randomUUID().toString();
        TaskResponseDto dto = new TaskResponseDto(UUID.fromString(id), "t", 0, Instant.EPOCH, Instant.EPOCH, false, Set.of(), UUID.randomUUID());

        TaskService stubService = new TaskService(null, null, null, null) {
            @Override
            public TaskResponseDto findById(String idStr) {
                assertEquals(id, idStr);
                return dto;
            }
        };

        TaskController controller = new TaskController(stubService);

        TaskResponseDto result = controller.findById(id);

        assertEquals(dto, result);
    }

    @Test
    void delete_returnsOkBody() {
        String id = UUID.randomUUID().toString();
        final List<String> deleted = new ArrayList<>();

        TaskService stubService = new TaskService(null, null, null, null) {
            @Override
            public void delete(String idStr) {
                deleted.add(idStr);
            }
        };

        TaskController controller = new TaskController(stubService);

        ResponseEntity<Map<String, String>> response = controller.delete(id);

        assertEquals(200, response.getStatusCode().value());
        assertNotNull(response.getBody());
        assertEquals("ok", response.getBody().get("status"));
        assertEquals(1, deleted.size());
        assertEquals(id, deleted.get(0));
    }

}