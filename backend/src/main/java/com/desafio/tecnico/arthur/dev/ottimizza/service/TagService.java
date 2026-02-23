package com.desafio.tecnico.arthur.dev.ottimizza.service;

import com.desafio.tecnico.arthur.dev.ottimizza.dto.TagRequestDto;
import com.desafio.tecnico.arthur.dev.ottimizza.dto.TagResponseDto;
import com.desafio.tecnico.arthur.dev.ottimizza.entity.Tag;
import com.desafio.tecnico.arthur.dev.ottimizza.entity.Task;
import com.desafio.tecnico.arthur.dev.ottimizza.exception.EntityNotFoundByIdException;
import com.desafio.tecnico.arthur.dev.ottimizza.mapper.TagMapper;
import com.desafio.tecnico.arthur.dev.ottimizza.repository.TagRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class TagService {

    private final TagRepository tagRepository;
    private final TagMapper tagMapper;

    public TagService(TagRepository tagRepository, TagMapper tagMapper) {
        this.tagRepository = tagRepository;
        this.tagMapper = tagMapper;
    }

    public List<TagResponseDto> findAll() {
        return tagRepository.findAll().stream()
                .map(tagMapper::toDto)
                .toList();
    }

    public TagResponseDto create(TagRequestDto requestDto) {
        Tag tag = tagMapper.toEntity(requestDto);
        tag = tagRepository.save(tag);
        return tagMapper.toDto(tag);
    }

    public TagResponseDto findById(String id) {
        Tag existingTag = tagRepository.findById(UUID.fromString(id))
                .orElseThrow(() -> new EntityNotFoundByIdException(id, "Tag"));
        return tagMapper.toDto(existingTag);
    }

    public TagResponseDto update(String id, TagRequestDto requestDto) {
        Tag existingTag = tagRepository.findById(UUID.fromString(id))
                .orElseThrow(() -> new EntityNotFoundByIdException(id, "Tag"));

        existingTag.setName(requestDto.name());
        Tag tag = tagRepository.save(existingTag);
        return tagMapper.toDto(tag);
    }

    public void delete(String id) {
        Tag existingTag = tagRepository.findById(UUID.fromString(id))
                .orElseThrow(() -> new EntityNotFoundByIdException(id, "Tag"));
        tagRepository.delete(existingTag);
    }

}
