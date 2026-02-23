package com.desafio.tecnico.arthur.dev.ottimizza.repository;

import com.desafio.tecnico.arthur.dev.ottimizza.entity.Board;
import com.desafio.tecnico.arthur.dev.ottimizza.entity.ColumnEntity;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class ColumnRepositoryTest {

    @Autowired
    private ColumnRepository columnRepository;

    @Autowired
    private BoardRepository boardRepository;

    @Test
    void shouldFindAllByBoardIdSuccess() {
        Board board = new Board();
        board.setName("Test Board");
        Board savedBoard = boardRepository.save(board);

        ColumnEntity column1 = new ColumnEntity();
        column1.setName("To Do");
        column1.setPosition(1);
        column1.setBoard(savedBoard);

        ColumnEntity column2 = new ColumnEntity();
        column2.setName("In Progress");
        column2.setPosition(0);
        column2.setBoard(savedBoard);

        ColumnEntity columnSaved1 = columnRepository.save(column1);
        ColumnEntity columnSaved2 = columnRepository.save(column2);

        List<ColumnEntity> foundColumns = columnRepository.findAllByBoardId(savedBoard.getId());

        assertEquals(2, foundColumns.size());
        assertTrue(foundColumns.stream().anyMatch(c -> c.getId().equals(column1.getId())));
        assertTrue(foundColumns.stream().anyMatch(c -> c.getId().equals(column2.getId())));
    }

    @Test
    void shouldReturnEmptyListWhenNoBoardMatchesId() {
        UUID nonExistentBoardId = UUID.randomUUID();

        List<ColumnEntity> foundColumns = columnRepository.findAllByBoardId(nonExistentBoardId);

        assertTrue(foundColumns.isEmpty());
    }
}