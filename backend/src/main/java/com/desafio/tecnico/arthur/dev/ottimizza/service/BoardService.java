package com.desafio.tecnico.arthur.dev.ottimizza.service;

import com.desafio.tecnico.arthur.dev.ottimizza.dto.BoardRequestDto;
import com.desafio.tecnico.arthur.dev.ottimizza.dto.BoardResponseDto;
import com.desafio.tecnico.arthur.dev.ottimizza.entity.Board;
import com.desafio.tecnico.arthur.dev.ottimizza.exception.EntityNotFoundByIdException;
import com.desafio.tecnico.arthur.dev.ottimizza.mapper.BoardMapper;
import com.desafio.tecnico.arthur.dev.ottimizza.repository.BoardRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class BoardService {

    private final BoardRepository boardRepository;
    private final BoardMapper boardMapper;

    public BoardService(BoardRepository boardRepository, BoardMapper boardMapper) {
        this.boardRepository = boardRepository;
        this.boardMapper = boardMapper;
    }

    public List<BoardResponseDto> findAll() {
        return boardRepository.findAll().stream()
                .map(boardMapper::toDto).toList();
    }

    public BoardResponseDto create(BoardRequestDto boardRequestDto) {
        Board board = boardMapper.toEntity(boardRequestDto);
        Board savedBoard = boardRepository.save(board);
        return boardMapper.toDto(savedBoard);
    }

    public BoardResponseDto update(String id, BoardRequestDto boardRequestDto) {
        Board existingBoard = boardRepository.findById(UUID.fromString(id))
                .orElseThrow(() -> new EntityNotFoundByIdException(id, "Board"));

        existingBoard.setName(boardRequestDto.name());

        Board updatedBoard = boardRepository.save(existingBoard);
        return boardMapper.toDto(updatedBoard);
    }

    public BoardResponseDto findById(String id) {
        Board existingBoard = boardRepository.findById(UUID.fromString(id))
                .orElseThrow(() -> new EntityNotFoundByIdException(id, "Board"));
        return boardMapper.toDto(existingBoard);
    }

    public void delete(String id) {
        Board existingBoard = boardRepository.findById(UUID.fromString(id))
                .orElseThrow(() -> new EntityNotFoundByIdException(id, "Board"));
        boardRepository.delete(existingBoard);
    }

}
