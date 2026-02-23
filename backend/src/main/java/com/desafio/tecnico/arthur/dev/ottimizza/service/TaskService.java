package com.desafio.tecnico.arthur.dev.ottimizza.service;

import com.desafio.tecnico.arthur.dev.ottimizza.dto.TaskRequestDto;
import com.desafio.tecnico.arthur.dev.ottimizza.dto.TaskResponseDto;
import com.desafio.tecnico.arthur.dev.ottimizza.entity.ColumnEntity;
import com.desafio.tecnico.arthur.dev.ottimizza.entity.Tag;
import com.desafio.tecnico.arthur.dev.ottimizza.entity.Task;
import com.desafio.tecnico.arthur.dev.ottimizza.exception.EntityNotFoundByIdException;
import com.desafio.tecnico.arthur.dev.ottimizza.exception.EntityNotFoundByNameException;
import com.desafio.tecnico.arthur.dev.ottimizza.mapper.TaskMapper;
import com.desafio.tecnico.arthur.dev.ottimizza.repository.ColumnRepository;
import com.desafio.tecnico.arthur.dev.ottimizza.repository.TagRepository;
import com.desafio.tecnico.arthur.dev.ottimizza.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final ColumnRepository columnRepository;
    private final TagRepository tagRepository;
    private final TaskMapper taskMapper;

    public TaskService(TaskRepository taskRepository, ColumnRepository columnRepository, TagRepository tagRepository, TaskMapper taskMapper) {
        this.taskRepository = taskRepository;
        this.columnRepository = columnRepository;
        this.tagRepository = tagRepository;
        this.taskMapper = taskMapper;
    }

    public List<TaskResponseDto> findAllByColumnId(String columnId) {
        columnRepository.findById(UUID.fromString(columnId)).orElseThrow(() -> new EntityNotFoundByIdException(columnId, "Column"));
        return taskRepository.findAllByColumnId(UUID.fromString(columnId))
                .stream()
                .map(taskMapper::toDto).toList();
    }

    public TaskResponseDto create(String columnId, TaskRequestDto taskRequestDto) {
        Task task = validate(UUID.fromString(columnId), taskRequestDto);
        Task savedTask = taskRepository.save(task);
        return taskMapper.toDto(savedTask);
    }

    public TaskResponseDto update(String id, TaskRequestDto taskRequestDto) {
        taskRepository.findById(UUID.fromString(id))
                .orElseThrow(() -> new EntityNotFoundByIdException(id, "Task"));

        Task task = validate(UUID.fromString(taskRequestDto.columnId()), taskRequestDto);
        task.setId(UUID.fromString(id));
        Task updatedTask = taskRepository.save(task);
        return taskMapper.toDto(updatedTask);
    }

    public TaskResponseDto findById(String id) {
        Task existingTask = taskRepository.findById(UUID.fromString(id))
                .orElseThrow(() -> new EntityNotFoundByIdException(id, "Task"));
        return taskMapper.toDto(existingTask);
    }

    public void delete(String id) {
        Task existingTask = taskRepository.findById(UUID.fromString(id))
                .orElseThrow(() -> new EntityNotFoundByIdException(id, "Task"));
        taskRepository.delete(existingTask);
    }

    private Set<Tag> validateTags(Set<String> tagNames) {
        Set<Tag> foundTags = tagRepository.findByNameIn(tagNames);

        Set<String> foundTagNames = foundTags.stream()
                .map(Tag::getName).collect(Collectors.toSet());

        Set<String> missingTagNames = tagNames.stream()
                .filter(name -> !foundTagNames.contains(name))
                .collect(Collectors.toSet());

        if (!missingTagNames.isEmpty()) {
            throw new EntityNotFoundByNameException(missingTagNames,"Tag(s)");
        }

        return foundTags;
    }

    private Task validate(UUID columnId, TaskRequestDto taskRequestDto) {
        ColumnEntity existingColumn = columnRepository.findById(columnId)
                .orElseThrow(() -> new EntityNotFoundByIdException(columnId, "Column"));

        Set<Tag> validatedTags = validateTags(taskRequestDto.tags());

        return taskMapper.toEntity(taskRequestDto, existingColumn, validatedTags);
    }


}
