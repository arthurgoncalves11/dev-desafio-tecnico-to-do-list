package com.desafio.tecnico.arthur.dev.ottimizza.controller;

import com.desafio.tecnico.arthur.dev.ottimizza.dto.BoardRequestDto;
import com.desafio.tecnico.arthur.dev.ottimizza.dto.BoardResponseDto;
import com.desafio.tecnico.arthur.dev.ottimizza.service.BoardService;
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
@RequestMapping("/api/v1/board")
@CrossOrigin(origins = "*")
@Validated
public class BoardController {

    private final BoardService boardService;

    public BoardController(BoardService boardService) {
        this.boardService = boardService;
    }

    @GetMapping
    public ResponseEntity<List<BoardResponseDto>> findAll() {
        List<BoardResponseDto> responseDtos = boardService.findAll();
        return ResponseEntity.status(HttpStatus.OK).body(responseDtos);
    }

    @PostMapping
    public ResponseEntity<BoardResponseDto> create(@RequestBody @Valid BoardRequestDto boardRequestDto) {
        BoardResponseDto responseDto = boardService.create(boardRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BoardResponseDto> update(@UUID @PathVariable String id, @Valid @RequestBody BoardRequestDto boardRequestDto) {
        BoardResponseDto responseDto = boardService.update(id, boardRequestDto);
        return ResponseEntity.status(HttpStatus.OK).body(responseDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BoardResponseDto> getById(@PathVariable @UUID String id) {
        BoardResponseDto responseDto = boardService.findById(id);
        return ResponseEntity.status(HttpStatus.OK).body(responseDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String,String>> delete(@PathVariable @UUID String id) {
        boardService.delete(id);
        HashMap<String, String> body = new HashMap<>();
        body.put("status", "ok");
        return ResponseEntity.status(HttpStatus.OK).body(body);
    }
}
