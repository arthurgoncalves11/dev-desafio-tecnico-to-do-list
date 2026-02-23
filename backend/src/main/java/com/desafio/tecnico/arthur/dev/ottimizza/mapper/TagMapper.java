package com.desafio.tecnico.arthur.dev.ottimizza.mapper;

import com.desafio.tecnico.arthur.dev.ottimizza.dto.TagRequestDto;
import com.desafio.tecnico.arthur.dev.ottimizza.dto.TagResponseDto;
import com.desafio.tecnico.arthur.dev.ottimizza.entity.Tag;
import org.springframework.stereotype.Component;

@Component
public class TagMapper {

    public TagResponseDto toDto(Tag tag) {
        return TagResponseDto.builder()
                .id(tag.getId())
                .name(tag.getName())
                .build();
    }

    public Tag toEntity(TagRequestDto requestDto) {
        return Tag.builder()
                .name(requestDto.name())
                .build();
    }
}
