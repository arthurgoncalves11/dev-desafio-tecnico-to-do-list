package com.desafio.tecnico.arthur.dev.ottimizza.mapper;

import com.desafio.tecnico.arthur.dev.ottimizza.dto.BoardRequestDto;
import com.desafio.tecnico.arthur.dev.ottimizza.dto.BoardResponseDto;
import com.desafio.tecnico.arthur.dev.ottimizza.entity.Board;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class BoardMapperTest {

    private final BoardMapper boardMapper = new BoardMapper();

    @Test
    @DisplayName("Should map Board entity to BoardResponseDto")
    void shouldMapBoardToDto() {
        UUID id = UUID.randomUUID();
        Board board = Board.builder()
                .id(id)
                .name("Test Board")
                .build();

        BoardResponseDto dto = boardMapper.toDto(board);

        assertNotNull(dto);
        assertEquals(board.getId(), dto.id());
        assertEquals(board.getName(), dto.name());
    }

    @Test
    @DisplayName("Should map BoardRequestDto to Board entity")
    void shouldMapRequestDtoToBoard() {
        BoardRequestDto dto = new BoardRequestDto("Test Board");

        Board board = boardMapper.toEntity(dto);

        assertNotNull(board);
        assertNull(board.getId());
        assertEquals(dto.name(), board.getName());
    }

    @Test
    @DisplayName("Should handle null Board entity when converting to DTO")
    void shouldHandleNullBoardToDto() {
        assertThrows(NullPointerException.class, () -> boardMapper.toDto(null));
    }

    @Test
    @DisplayName("Should handle null BoardRequestDto when converting to entity")
    void shouldHandleNullRequestDtoToEntity() {
        assertThrows(NullPointerException.class, () -> boardMapper.toEntity(null));
    }

}