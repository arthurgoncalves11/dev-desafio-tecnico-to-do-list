package com.desafio.tecnico.arthur.dev.ottimizza.mapper;

import com.desafio.tecnico.arthur.dev.ottimizza.dto.ColumnRequestDto;
import com.desafio.tecnico.arthur.dev.ottimizza.dto.ColumnResponseDto;
import com.desafio.tecnico.arthur.dev.ottimizza.entity.ColumnEntity;
import org.springframework.stereotype.Component;

@Component
public class ColumnMapper {

    public ColumnResponseDto toDto(ColumnEntity columnEntity) {
        return ColumnResponseDto.builder()
                .id(columnEntity.getId())
                .name(columnEntity.getName())
                .position(columnEntity.getPosition())
                .boardId(columnEntity.getBoard().getId())
                .build();
    }

    public ColumnEntity toEntity(ColumnRequestDto columnRequestDto) {
        return ColumnEntity.builder()
                .name(columnRequestDto.name())
                .position(columnRequestDto.position())
                .build();
    }
}
