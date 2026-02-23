package com.desafio.tecnico.arthur.dev.ottimizza.repository;

import com.desafio.tecnico.arthur.dev.ottimizza.entity.Board;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface BoardRepository extends JpaRepository<Board, UUID> {
}
