package com.desafio.tecnico.arthur.dev.ottimizza.mapper;

import com.desafio.tecnico.arthur.dev.ottimizza.dto.TaskRequestDto;
import com.desafio.tecnico.arthur.dev.ottimizza.dto.TaskResponseDto;
import com.desafio.tecnico.arthur.dev.ottimizza.entity.ColumnEntity;
import com.desafio.tecnico.arthur.dev.ottimizza.entity.Tag;
import com.desafio.tecnico.arthur.dev.ottimizza.entity.Task;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.Set;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class TaskMapperTest {

    private TaskMapper taskMapper;

    @BeforeEach
    void setUp() {
        taskMapper = new TaskMapper();
    }

    @Test
    @DisplayName("Should convert Task entity to TaskResponseDto successfully")
    void toDto_ShouldConvertEntityToDto() {
        // Arrange
        UUID taskId = UUID.randomUUID();
        UUID columnId = UUID.randomUUID();

        ColumnEntity column = ColumnEntity.builder()
                .id(columnId)
                .name("Col")
                .position(0)
                .build();

        Tag tag1 = Tag.builder().name("bug").build();
        Tag tag2 = Tag.builder().name("feature").build();

        Task task = Task.builder()
                .id(taskId)
                .name("Fix issue")
                .position(1)
                .createdAt(Instant.now())
                .dueDate(Instant.now())
                .completed(false)
                .column(column)
                .tags(Set.of(tag1, tag2))
                .build();

        // Act
        TaskResponseDto result = taskMapper.toDto(task);

        // Assert
        assertNotNull(result);
        assertEquals(taskId, result.id());
        assertEquals("Fix issue", result.name());
        assertEquals(1, result.position());
        assertEquals(task.getColumn().getId(), result.columnId());
        assertTrue(result.tags().contains("bug"));
        assertTrue(result.tags().contains("feature"));
    }

    @Test
    @DisplayName("Should convert TaskRequestDto to Task entity successfully")
    void toEntity_ShouldConvertDtoToEntity() {
        // Arrange
        UUID columnId = UUID.randomUUID();
        Instant createdAt = Instant.now();
        Instant dueDate = Instant.now();

        TaskRequestDto requestDto = new TaskRequestDto(
                "Implement",
                2,
                createdAt,
                dueDate,
                true,
                Set.of("bug"),
                columnId.toString()
        );

        ColumnEntity column = ColumnEntity.builder()
                .id(columnId)
                .name("Backlog")
                .position(0)
                .build();

        Tag tag = Tag.builder().name("bug").build();

        // Act
        Task result = taskMapper.toEntity(requestDto, column, Set.of(tag));

        // Assert
        assertNotNull(result);
        assertNull(result.getId());
        assertEquals("Implement", result.getName());
        assertEquals(2, result.getPosition());
        assertEquals(createdAt, result.getCreatedAt());
        assertEquals(dueDate, result.getDueDate());
        assertTrue(result.getCompleted());
        assertEquals(column, result.getColumn());
        assertEquals(1, result.getTags().size());
        assertTrue(result.getTags().stream().anyMatch(t -> "bug".equals(t.getName())));
    }

}