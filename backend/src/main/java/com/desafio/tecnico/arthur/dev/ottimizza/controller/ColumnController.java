package com.desafio.tecnico.arthur.dev.ottimizza.controller;

import com.desafio.tecnico.arthur.dev.ottimizza.dto.ColumnRequestDto;
import com.desafio.tecnico.arthur.dev.ottimizza.dto.ColumnResponseDto;
import com.desafio.tecnico.arthur.dev.ottimizza.service.ColumnService;
import jakarta.validation.Valid;
import org.hibernate.validator.constraints.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/column")
@CrossOrigin(origins = "*")
@Validated
public class ColumnController {

    private final ColumnService columnService;

    public ColumnController(ColumnService columnService) {
        this.columnService = columnService;
    }

    @GetMapping("/from/{boardId}")
    public ResponseEntity<List<ColumnResponseDto>> findAllByBoardId(@PathVariable String boardId) {
        return ResponseEntity.ok(columnService.findAllByBoardId(boardId));
    }

    @PostMapping
    public ResponseEntity<ColumnResponseDto> create(@RequestBody @Valid ColumnRequestDto columnRequestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(columnService.crete(columnRequestDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ColumnResponseDto> update(@UUID @PathVariable String id, @Valid @RequestBody ColumnRequestDto columnRequestDto) {
        return ResponseEntity.ok(columnService.update(id, columnRequestDto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ColumnResponseDto> getById(@UUID @PathVariable String id) {
        return ResponseEntity.ok(columnService.getColumnById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String,String>> delete(@UUID @PathVariable String id) {
        columnService.delete(id);
        HashMap<String,String> body = new HashMap<>();
        body.put("status", "ok");
        return ResponseEntity.ok(body);
    }
}
