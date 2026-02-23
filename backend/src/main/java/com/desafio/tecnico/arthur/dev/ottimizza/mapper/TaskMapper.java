package com.desafio.tecnico.arthur.dev.ottimizza.mapper;

import com.desafio.tecnico.arthur.dev.ottimizza.dto.TaskRequestDto;
import com.desafio.tecnico.arthur.dev.ottimizza.dto.TaskResponseDto;
import com.desafio.tecnico.arthur.dev.ottimizza.entity.ColumnEntity;
import com.desafio.tecnico.arthur.dev.ottimizza.entity.Tag;
import com.desafio.tecnico.arthur.dev.ottimizza.entity.Task;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.stream.Collectors;

@Component
public class TaskMapper {

    public TaskResponseDto toDto(Task task) {
        return TaskResponseDto.builder()
                .id(task.getId())
                .name(task.getName())
                .position(task.getPosition())
                .createdAt(task.getCreatedAt())
                .dueDate(task.getDueDate())
                .completed(task.getCompleted())
                .tags(task.getTags()
                        .stream()
                        .map(Tag::getName)
                        .collect(Collectors.toSet()))
                .columnId(task.getColumn().getId())
                .build();
    }

    public Task toEntity(TaskRequestDto dto, ColumnEntity column, Set<Tag> tags) {
        return Task.builder()
                .name(dto.name())
                .position(dto.position())
                .createdAt(dto.createdAt())
                .dueDate(dto.dueDate())
                .completed(dto.completed())
                .column(column)
                .tags(tags)
                .build();
    }

}
