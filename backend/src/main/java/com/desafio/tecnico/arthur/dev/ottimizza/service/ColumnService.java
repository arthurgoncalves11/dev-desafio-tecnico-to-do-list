package com.desafio.tecnico.arthur.dev.ottimizza.service;

import com.desafio.tecnico.arthur.dev.ottimizza.dto.ColumnRequestDto;
import com.desafio.tecnico.arthur.dev.ottimizza.dto.ColumnResponseDto;
import com.desafio.tecnico.arthur.dev.ottimizza.entity.Board;
import com.desafio.tecnico.arthur.dev.ottimizza.entity.ColumnEntity;
import com.desafio.tecnico.arthur.dev.ottimizza.exception.EntityNotFoundByIdException;
import com.desafio.tecnico.arthur.dev.ottimizza.mapper.ColumnMapper;
import com.desafio.tecnico.arthur.dev.ottimizza.repository.BoardRepository;
import com.desafio.tecnico.arthur.dev.ottimizza.repository.ColumnRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ColumnService {

    private final ColumnRepository columnRepository;
    private final BoardRepository boardRepository;
    private final ColumnMapper columnMapper;

    public ColumnService(ColumnRepository columnRepository, BoardRepository boardRepository, ColumnMapper columnMapper) {
        this.columnRepository = columnRepository;
        this.boardRepository = boardRepository;
        this.columnMapper = columnMapper;
    }

    public List<ColumnResponseDto> findAllByBoardId(String boardId){
        boardRepository.findById(UUID.fromString(boardId)).orElseThrow(() -> new EntityNotFoundByIdException(boardId, "Board"));
        return columnRepository.findAllByBoardId(UUID.fromString(boardId)).stream()
                .map(columnMapper::toDto).toList();
    }

    public ColumnResponseDto crete(ColumnRequestDto columnRequestDto) {
        ColumnEntity column = columnMapper.toEntity(columnRequestDto);
        Board existingBoard = boardRepository.findById(columnRequestDto.boardId())
                .orElseThrow(() -> new EntityNotFoundByIdException(columnRequestDto.boardId(), "Board"));
        column.setBoard(existingBoard);
        ColumnEntity savedColumn = columnRepository.save(column);
        return columnMapper.toDto(savedColumn);
    }

    public ColumnResponseDto update(String id,ColumnRequestDto columnRequestDto) {
        ColumnEntity existingColumn = columnRepository.findById(UUID.fromString(id))
                .orElseThrow(() -> new EntityNotFoundByIdException(id, "Column"));

        existingColumn.setName(columnRequestDto.name());
        existingColumn.setPosition(columnRequestDto.position());

        Board existingBoard = boardRepository.findById(columnRequestDto.boardId())
                .orElseThrow(() -> new EntityNotFoundByIdException(columnRequestDto.boardId(), "Board"));
        existingColumn.setBoard(existingBoard);

        ColumnEntity updatedColumn = columnRepository.save(existingColumn);
        return columnMapper.toDto(updatedColumn);
    }

    public ColumnResponseDto getColumnById(String id) {
        ColumnEntity existingColumn = columnRepository.findById(UUID.fromString(id))
                .orElseThrow(() -> new EntityNotFoundByIdException(id, "Column"));
        return columnMapper.toDto(existingColumn);
    }

    public void delete(String id) {
        ColumnEntity existingColumn = columnRepository.findById(UUID.fromString(id))
                .orElseThrow(() -> new EntityNotFoundByIdException(id, "Column"));
        columnRepository.delete(existingColumn);
    }
}
