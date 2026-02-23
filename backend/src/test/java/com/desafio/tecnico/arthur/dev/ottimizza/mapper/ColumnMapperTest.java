package com.desafio.tecnico.arthur.dev.ottimizza.mapper;

import com.desafio.tecnico.arthur.dev.ottimizza.dto.ColumnRequestDto;
import com.desafio.tecnico.arthur.dev.ottimizza.dto.ColumnResponseDto;
import com.desafio.tecnico.arthur.dev.ottimizza.entity.Board;
import com.desafio.tecnico.arthur.dev.ottimizza.entity.ColumnEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ColumnMapperTest {


    private ColumnMapper columnMapper;

    @BeforeEach
    void setUp() {
        columnMapper = new ColumnMapper();
    }

    @Test
    @DisplayName("Should convert ColumnEntity to ColumnResponseDto successfully")
    void toDto_ShouldConvertEntityToDto() {
        // Arrange
        UUID columnId = UUID.randomUUID();
        UUID boardId = UUID.randomUUID();

        Board board = Board.builder()
                .id(boardId)
                .name("Test Board")
                .build();

        ColumnEntity columnEntity = ColumnEntity.builder()
                .id(columnId)
                .name("To Do")
                .position(0)
                .board(board)
                .build();

        // Act
        ColumnResponseDto result = columnMapper.toDto(columnEntity);

        // Assert
        assertNotNull(result);
        assertEquals(columnId, result.id());
        assertEquals("To Do", result.name());
        assertEquals(0, result.position());
        assertEquals(boardId, result.boardId());
    }

    @Test
    @DisplayName("Should convert ColumnRequestDto to ColumnEntity successfully")
    void toEntity_ShouldConvertDtoToEntity() {
        // Arrange
        UUID boardId = UUID.randomUUID();
        ColumnRequestDto requestDto = new ColumnRequestDto(
                "In Progress",
                1,
                boardId
        );

        // Act
        ColumnEntity result = columnMapper.toEntity(requestDto);

        // Assert
        assertNotNull(result);
        assertNull(result.getId());
        assertEquals("In Progress", result.getName());
        assertEquals(1, result.getPosition());
        assertNull(result.getBoard());
    }

    @Test
    @DisplayName("Should handle null board in toDto")
    void toDto_ShouldHandleNullBoard() {
        // Arrange
        ColumnEntity columnEntity = ColumnEntity.builder()
                .id(UUID.randomUUID())
                .name("Done")
                .position(2)
                .build();

        // Act & Assert
        assertThrows(NullPointerException.class, () -> columnMapper.toDto(columnEntity));
    }

}