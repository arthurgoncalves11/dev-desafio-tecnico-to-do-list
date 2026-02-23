package com.desafio.tecnico.arthur.dev.ottimizza.controller;

import com.desafio.tecnico.arthur.dev.ottimizza.dto.TagRequestDto;
import com.desafio.tecnico.arthur.dev.ottimizza.dto.TagResponseDto;
import com.desafio.tecnico.arthur.dev.ottimizza.service.TagService;
import org.hibernate.validator.constraints.UUID;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/tag")
@CrossOrigin(origins = "*")
@Validated
public class TagController {

    private final TagService tagService;

    public TagController(TagService tagService) {
        this.tagService = tagService;
    }

    @GetMapping
    public List<TagResponseDto> findAll() {
        return tagService.findAll();
    }

    @PostMapping
    public TagResponseDto create(@RequestBody TagRequestDto requestDto) {
        return tagService.create(requestDto);
    }

    @PutMapping("/{id}")
    public TagResponseDto update(@UUID @PathVariable String id, @RequestBody TagRequestDto requestDto) {
        return tagService.update(id,requestDto);
    }

    @GetMapping("/{id}")
    public TagResponseDto findById(@UUID @PathVariable String id) {
        return tagService.findById(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String,String>> delete(@UUID @PathVariable String id) {
        tagService.delete(id);
        HashMap<String,String> body = new HashMap<>();
        body.put("status", "ok");
        return ResponseEntity.ok(body);
    }
}
