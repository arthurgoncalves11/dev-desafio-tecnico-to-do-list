package com.desafio.tecnico.arthur.dev.ottimizza.controller;

import com.desafio.tecnico.arthur.dev.ottimizza.dto.TaskRequestDto;
import com.desafio.tecnico.arthur.dev.ottimizza.dto.TaskResponseDto;
import com.desafio.tecnico.arthur.dev.ottimizza.service.TaskService;
import jakarta.validation.Valid;
import org.hibernate.validator.constraints.UUID;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/task")
@CrossOrigin(origins = "*")
@Validated
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/from/{columnId}")
    public List<TaskResponseDto> findAllByColumnId(@UUID @PathVariable String columnId) {
        return taskService.findAllByColumnId(columnId);
    }

    @PostMapping("/from/{columnId}")
    public TaskResponseDto create(@UUID @PathVariable String columnId,@Valid @RequestBody TaskRequestDto taskRequestDto) {
        return taskService.create(columnId, taskRequestDto);
    }

    @PutMapping("/{id}")
    public TaskResponseDto update(@UUID @PathVariable String id,@Valid @RequestBody TaskRequestDto taskRequestDto) {
        return taskService.update(id, taskRequestDto);
    }

    @GetMapping("/{id}")
    public TaskResponseDto findById(@UUID @PathVariable String id) {
        return taskService.findById(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String,String>> delete(@UUID @PathVariable String id) {
        taskService.delete(id);
        HashMap<String,String> body = new HashMap<>();
        body.put("status", "ok");
        return ResponseEntity.ok(body);
    }

}
