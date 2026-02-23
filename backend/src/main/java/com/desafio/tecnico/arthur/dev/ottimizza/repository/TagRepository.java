package com.desafio.tecnico.arthur.dev.ottimizza.repository;

import com.desafio.tecnico.arthur.dev.ottimizza.entity.Tag;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Set;
import java.util.UUID;

public interface TagRepository extends JpaRepository<Tag, UUID> {

    Set<Tag> findByNameIn(Set<String> names);
}
