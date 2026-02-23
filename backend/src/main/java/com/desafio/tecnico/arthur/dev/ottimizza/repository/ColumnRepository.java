package com.desafio.tecnico.arthur.dev.ottimizza.repository;

import com.desafio.tecnico.arthur.dev.ottimizza.entity.ColumnEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ColumnRepository extends JpaRepository<ColumnEntity, UUID> {

    List<ColumnEntity> findAllByBoardId(UUID boardId);
}
