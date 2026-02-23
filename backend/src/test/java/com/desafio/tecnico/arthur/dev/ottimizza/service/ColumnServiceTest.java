package com.desafio.tecnico.arthur.dev.ottimizza.service;

import com.desafio.tecnico.arthur.dev.ottimizza.dto.ColumnRequestDto;
import com.desafio.tecnico.arthur.dev.ottimizza.dto.ColumnResponseDto;
import com.desafio.tecnico.arthur.dev.ottimizza.entity.Board;
import com.desafio.tecnico.arthur.dev.ottimizza.entity.ColumnEntity;
import com.desafio.tecnico.arthur.dev.ottimizza.exception.EntityNotFoundByIdException;
import com.desafio.tecnico.arthur.dev.ottimizza.mapper.ColumnMapper;
import com.desafio.tecnico.arthur.dev.ottimizza.repository.BoardRepository;
import com.desafio.tecnico.arthur.dev.ottimizza.repository.ColumnRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.never;

class ColumnServiceTest {

    @Mock
    private ColumnRepository columnRepository;

    @Mock
    private BoardRepository boardRepository;

    @Mock
    private ColumnMapper columnMapper;

    @InjectMocks
    private ColumnService columnService;

    private UUID boardId;
    private UUID columnId;
    private Board board;
    private ColumnEntity columnEntity;
    private ColumnRequestDto columnRequestDto;
    private ColumnResponseDto columnResponseDto;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        boardId = UUID.randomUUID();
        columnId = UUID.randomUUID();

        board = new Board();
        board.setId(boardId);
        board.setName("Test Board");

        columnEntity = new ColumnEntity();
        columnEntity.setId(columnId);
        columnEntity.setName("To Do");
        columnEntity.setPosition(1);
        columnEntity.setBoard(board);

        columnRequestDto = new ColumnRequestDto("To Do", 1, boardId);
        columnResponseDto = new ColumnResponseDto(columnId, "To Do", 1, boardId);
    }

    @Test
    void findAllByBoardIdShouldReturnColumnsList() {
        // Arrange
        when(boardRepository.findById(boardId)).thenReturn(Optional.of(board));
        when(columnRepository.findAllByBoardId(boardId)).thenReturn(List.of(columnEntity));
        when(columnMapper.toDto(columnEntity)).thenReturn(columnResponseDto);

        // Act
        List<ColumnResponseDto> result = columnService.findAllByBoardId(boardId.toString());

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("To Do", result.get(0).name());
        verify(boardRepository).findById(boardId);
        verify(columnRepository).findAllByBoardId(boardId);
    }

    @Test
    void findAllByBoardIdShouldThrowExceptionWhenBoardNotFound() {
        // Arrange
        UUID invalidBoardId = UUID.randomUUID();
        when(boardRepository.findById(invalidBoardId)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(EntityNotFoundByIdException.class,
                () -> columnService.findAllByBoardId(invalidBoardId.toString()));
        verify(boardRepository).findById(invalidBoardId);
    }

    @Test
    void createShouldCreateColumn() {
        // Arrange
        when(columnMapper.toEntity(columnRequestDto)).thenReturn(columnEntity);
        when(boardRepository.findById(boardId)).thenReturn(Optional.of(board));
        when(columnRepository.save(any(ColumnEntity.class))).thenReturn(columnEntity);
        when(columnMapper.toDto(columnEntity)).thenReturn(columnResponseDto);

        // Act
        ColumnResponseDto result = columnService.crete(columnRequestDto);

        // Assert
        assertNotNull(result);
        assertEquals("To Do", result.name());
        assertEquals(1, result.position());
        verify(boardRepository).findById(boardId);
        verify(columnRepository).save(any(ColumnEntity.class));
        verify(columnMapper).toDto(columnEntity);
    }

    @Test
    void createShouldThrowExceptionWhenBoardNotFound() {
        // Arrange
        when(columnMapper.toEntity(columnRequestDto)).thenReturn(columnEntity);
        when(boardRepository.findById(boardId)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(EntityNotFoundByIdException.class,
                () -> columnService.crete(columnRequestDto));
        verify(boardRepository).findById(boardId);
        verify(columnRepository, never()).save(any());
    }

    @Test
    void updateShouldUpdateColumn() {
        // Arrange
        when(columnRepository.findById(columnId)).thenReturn(Optional.of(columnEntity));
        when(boardRepository.findById(boardId)).thenReturn(Optional.of(board));
        when(columnRepository.save(any(ColumnEntity.class))).thenReturn(columnEntity);
        when(columnMapper.toDto(columnEntity)).thenReturn(columnResponseDto);

        // Act
        ColumnResponseDto result = columnService.update(columnId.toString(), columnRequestDto);

        // Assert
        assertNotNull(result);
        assertEquals("To Do", result.name());
        assertEquals(1, result.position());
        verify(columnRepository).findById(columnId);
        verify(boardRepository).findById(boardId);
        verify(columnRepository).save(any(ColumnEntity.class));
    }

    @Test
    void updateShouldThrowExceptionWhenColumnNotFound() {
        // Arrange
        UUID invalidColumnId = UUID.randomUUID();
        when(columnRepository.findById(invalidColumnId)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(EntityNotFoundByIdException.class,
                () -> columnService.update(invalidColumnId.toString(), columnRequestDto));
        verify(columnRepository).findById(invalidColumnId);
        verify(columnRepository, never()).save(any());
    }

    @Test
    void getColumnByIdShouldReturnColumn() {
        // Arrange
        when(columnRepository.findById(columnId)).thenReturn(Optional.of(columnEntity));
        when(columnMapper.toDto(columnEntity)).thenReturn(columnResponseDto);

        // Act
        ColumnResponseDto result = columnService.getColumnById(columnId.toString());

        // Assert
        assertNotNull(result);
        assertEquals(columnId, result.id());
        assertEquals("To Do", result.name());
        assertEquals(1, result.position());
        verify(columnRepository).findById(columnId);
        verify(columnMapper).toDto(columnEntity);
    }

    @Test
    void getColumnByIdShouldThrowExceptionWhenNotFound() {
        // Arrange
        UUID invalidId = UUID.randomUUID();
        when(columnRepository.findById(invalidId)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(EntityNotFoundByIdException.class,
                () -> columnService.getColumnById(invalidId.toString()));
        verify(columnRepository).findById(invalidId);
    }

    @Test
    void deleteShouldDeleteColumn() {
        // Arrange
        when(columnRepository.findById(columnId)).thenReturn(Optional.of(columnEntity));
        doNothing().when(columnRepository).delete(columnEntity);

        // Act
        columnService.delete(columnId.toString());

        // Assert
        verify(columnRepository).findById(columnId);
        verify(columnRepository).delete(columnEntity);
    }

    @Test
    void deleteShouldThrowExceptionWhenColumnNotFound() {
        // Arrange
        UUID invalidId = UUID.randomUUID();
        when(columnRepository.findById(invalidId)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(EntityNotFoundByIdException.class,
                () -> columnService.delete(invalidId.toString()));
        verify(columnRepository).findById(invalidId);
        verify(columnRepository, never()).delete(any());
    }
}