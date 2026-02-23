package com.desafio.tecnico.arthur.dev.ottimizza.service;

import com.desafio.tecnico.arthur.dev.ottimizza.dto.BoardRequestDto;
import com.desafio.tecnico.arthur.dev.ottimizza.dto.BoardResponseDto;
import com.desafio.tecnico.arthur.dev.ottimizza.entity.Board;
import com.desafio.tecnico.arthur.dev.ottimizza.entity.ColumnEntity;
import com.desafio.tecnico.arthur.dev.ottimizza.mapper.BoardMapper;
import com.desafio.tecnico.arthur.dev.ottimizza.repository.BoardRepository;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class BoardServiceTest {

    @Mock
    BoardRepository boardRepository;

    @Mock
    BoardMapper boardMapper;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    void findAllSuccesShouldReturnMultipleBoards() {
        //Arrange
        List<ColumnEntity> columns = new ArrayList<>();
        Board board1 = new Board(UUID.randomUUID(), "Test 1", columns);
        Board board2 = new Board(UUID.randomUUID(), "Test 2", columns);
        Board board3 = new Board(UUID.randomUUID(), "Test 3", columns);

            List<Board> boards = List.of(board1, board2, board3);

        when(boardRepository.findAll()).thenReturn(boards);

        when(boardMapper.toDto(any(Board.class))).thenAnswer(invocation -> {
            Board board = invocation.getArgument(0);
            return new BoardResponseDto(board.getId(), board.getName());
        });

        BoardService boardService = new BoardService(boardRepository, boardMapper);

        //Act
        List<BoardResponseDto> result = boardService.findAll();

        //Assert
        assertNotNull(result);
        assertEquals(boards.size(), result.size());
    }

    @Test
    void createShouldSaveAndReturnBoard() {
        //Arrange
        BoardRequestDto requestDto = new BoardRequestDto("New Board");
        UUID boardId = UUID.randomUUID();
        Board board = new Board(boardId, "New Board", new ArrayList<>());
        BoardResponseDto responseDto = new BoardResponseDto(boardId, "New Board");

        when(boardMapper.toEntity(requestDto)).thenReturn(board);
        when(boardRepository.save(board)).thenReturn(board);
        when(boardMapper.toDto(board)).thenReturn(responseDto);

        BoardService boardService = new BoardService(boardRepository, boardMapper);

        //Act
        BoardResponseDto result = boardService.create(requestDto);

        //Assert
        assertNotNull(result);
        assertEquals(requestDto.name(), result.name());
    }

    @Test
    void updateShouldModifyAndReturnBoard() {
        //Arrange
        UUID boardId = UUID.randomUUID();
        BoardRequestDto requestDto = new BoardRequestDto("Updated Board");
        Board existingBoard = new Board(boardId, "Old Board", new ArrayList<>());
        BoardResponseDto responseDto = new BoardResponseDto(boardId, "Updated Board");

        BoardMapper boardMapper = mock(BoardMapper.class);
        when(boardRepository.findById(boardId)).thenReturn(java.util.Optional.of(existingBoard));
        when(boardRepository.save(existingBoard)).thenReturn(existingBoard);
        when(boardMapper.toDto(existingBoard)).thenReturn(responseDto);

        BoardService boardService = new BoardService(boardRepository, boardMapper);

        //Act
        BoardResponseDto result = boardService.update(boardId.toString(), requestDto);

        //Assert
        assertNotNull(result);
        assertEquals("Updated Board", result.name());
        verify(boardRepository, times(1)).findById(boardId);
        verify(boardRepository, times(1)).save(existingBoard);
    }

    @Test
    void findByIdShouldReturnBoard() {
        //Arrange
        UUID boardId = UUID.randomUUID();
        Board board = new Board(boardId, "Test Board", new ArrayList<>());
        BoardResponseDto responseDto = new BoardResponseDto(boardId, "Test Board");

        BoardMapper boardMapper = mock(BoardMapper.class);
        when(boardRepository.findById(boardId)).thenReturn(java.util.Optional.of(board));
        when(boardMapper.toDto(board)).thenReturn(responseDto);

        BoardService boardService = new BoardService(boardRepository, boardMapper);

        //Act
        BoardResponseDto result = boardService.findById(boardId.toString());

        //Assert
        assertNotNull(result);
        assertEquals("Test Board", result.name());
        verify(boardRepository, times(1)).findById(boardId);
        verify(boardMapper, times(1)).toDto(board);
    }

    @Test
    void deleteShouldRemoveBoard() {
        //Arrange
        UUID boardId = UUID.randomUUID();
        Board board = new Board(boardId, "Test Board", new ArrayList<>());

        BoardMapper boardMapper = mock(BoardMapper.class);
        when(boardRepository.findById(boardId)).thenReturn(java.util.Optional.of(board));

        BoardService boardService = new BoardService(boardRepository, boardMapper);

        //Act
        boardService.delete(boardId.toString());

        //Assert
        verify(boardRepository, times(1)).findById(boardId);
        verify(boardRepository, times(1)).delete(board);
    }
}