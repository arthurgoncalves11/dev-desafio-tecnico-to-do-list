package com.desafio.tecnico.arthur.dev.ottimizza.mapper;

import com.desafio.tecnico.arthur.dev.ottimizza.dto.BoardRequestDto;
import com.desafio.tecnico.arthur.dev.ottimizza.dto.BoardResponseDto;
import com.desafio.tecnico.arthur.dev.ottimizza.entity.Board;
import org.springframework.stereotype.Component;

@Component
public class BoardMapper {

    public BoardResponseDto toDto(Board board) {
        return BoardResponseDto.builder()
                .id(board.getId())
                .name(board.getName())
                .build();
    }

    public Board toEntity(BoardRequestDto boardRequestDto) {
        return Board.builder()
                .name(boardRequestDto.name())
                .build();
    }
}
