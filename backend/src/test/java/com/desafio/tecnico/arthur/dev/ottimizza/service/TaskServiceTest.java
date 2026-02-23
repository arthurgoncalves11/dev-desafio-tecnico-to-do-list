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
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.never;

class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;
    @Mock
    private ColumnRepository columnRepository;
    @Mock
    private TagRepository tagRepository;
    @Mock
    private TaskMapper taskMapper;

    @InjectMocks
    private TaskService taskService;

    private Task task;
    private ColumnEntity column;
    private TaskResponseDto taskResponseDto;
    private TaskRequestDto taskRequestDto;
    private UUID columnId;
    private UUID taskId;
    private Set<Tag> tags;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        columnId = UUID.randomUUID();
        taskId = UUID.randomUUID();
        task = new Task();
        task.setId(taskId);
        column = new ColumnEntity();

        Tag tag1 = new Tag();
        tag1.setName("tag1");
        Tag tag2 = new Tag();
        tag2.setName("tag2");
        tags = Set.of(tag1, tag2);

        taskRequestDto = TaskRequestDto.builder()
                .name("Test Task")
                .position(1)
                .dueDate(null)
                .completed(false)
                .tags(Set.of("tag1", "tag2"))
                .columnId(columnId.toString())
                .build();

        taskResponseDto = TaskResponseDto.builder()
                .id(taskId)
                .name("Test Task")
                .position(1)
                .dueDate(null)
                .completed(false)
                .tags(Set.of("tag1", "tag2"))
                .columnId(columnId)
                .build();
    }

    @Test
    void findAllByColumnId() {
        //Arrange
        when(columnRepository.findById(columnId)).thenReturn(Optional.of(column));
        when(taskRepository.findAllByColumnId(columnId)).thenReturn(List.of(task));
        when(taskMapper.toDto(task)).thenReturn(taskResponseDto);

        //Act
        List<TaskResponseDto> result = taskService.findAllByColumnId(columnId.toString());

        //Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Test Task", result.get(0).name());
        verify(columnRepository).findById(columnId);
        verify(taskRepository).findAllByColumnId(columnId);
        verify(taskMapper).toDto(task);
    }

    @Test
    void findAllByColumnId_columnNotFound() {
        //Arrange
        when(columnRepository.findById(columnId)).thenReturn(Optional.empty());

        //Act & Assert
        assertThrows(EntityNotFoundByIdException.class,
                () -> taskService.findAllByColumnId(columnId.toString()));
        verify(columnRepository).findById(columnId);
        verify(taskRepository, never()).findAllByColumnId(any());
    }

    @Test
    void create() {
        //Arrange
        when(columnRepository.findById(columnId)).thenReturn(Optional.of(column));
        when(tagRepository.findByNameIn(Set.of("tag1", "tag2"))).thenReturn(tags);
        when(taskMapper.toEntity(taskRequestDto, column, tags)).thenReturn(task);
        when(taskRepository.save(task)).thenReturn(task);
        when(taskMapper.toDto(task)).thenReturn(taskResponseDto);

        //Act
        TaskResponseDto result = taskService.create(columnId.toString(), taskRequestDto);

        //Assert
        assertNotNull(result);
        assertEquals("Test Task", result.name());
        verify(columnRepository).findById(columnId);
        verify(tagRepository).findByNameIn(Set.of("tag1", "tag2"));
        verify(taskRepository).save(task);
        verify(taskMapper).toDto(task);
    }

    @Test
    void create_columnNotFound() {
        //Arrange
        when(columnRepository.findById(columnId)).thenReturn(Optional.empty());

        //Act & Assert
        assertThrows(EntityNotFoundByIdException.class,
                () -> taskService.create(columnId.toString(), taskRequestDto));
        verify(columnRepository).findById(columnId);
        verify(taskRepository, never()).save(any());
    }

    @Test
    void create_tagNotFound() {
        //Arrange
        when(columnRepository.findById(columnId)).thenReturn(Optional.of(column));
        when(tagRepository.findByNameIn(Set.of("tag1", "tag2"))).thenReturn(Set.of());

        //Act & Assert
        assertThrows(EntityNotFoundByNameException.class,
                () -> taskService.create(columnId.toString(), taskRequestDto));
        verify(columnRepository).findById(columnId);
        verify(tagRepository).findByNameIn(Set.of("tag1", "tag2"));
        verify(taskRepository, never()).save(any());
    }

    @Test
    void update() {
        //Arrange
        when(taskRepository.findById(taskId)).thenReturn(Optional.of(task));
        when(columnRepository.findById(columnId)).thenReturn(Optional.of(column));
        when(tagRepository.findByNameIn(Set.of("tag1", "tag2"))).thenReturn(tags);
        when(taskMapper.toEntity(taskRequestDto, column, tags)).thenReturn(task);
        when(taskRepository.save(task)).thenReturn(task);
        when(taskMapper.toDto(task)).thenReturn(taskResponseDto);

        //Act
        TaskResponseDto result = taskService.update(taskId.toString(), taskRequestDto);

        //Assert
        assertNotNull(result);
        assertEquals("Test Task", result.name());
        verify(taskRepository).findById(taskId);
        verify(columnRepository).findById(columnId);
        verify(taskRepository).save(task);
    }

    @Test
    void update_taskNotFound() {
        //Arrange
        when(taskRepository.findById(taskId)).thenReturn(Optional.empty());

        //Act & Assert
        assertThrows(EntityNotFoundByIdException.class,
                () -> taskService.update(taskId.toString(), taskRequestDto));
        verify(taskRepository).findById(taskId);
        verify(taskRepository, never()).save(any());
    }

    @Test
    void findById() {
        //Arrange
        when(taskRepository.findById(taskId)).thenReturn(Optional.of(task));
        when(taskMapper.toDto(task)).thenReturn(taskResponseDto);

        //Act
        TaskResponseDto result = taskService.findById(taskId.toString());

        //Assert
        assertNotNull(result);
        assertEquals("Test Task", result.name());
        verify(taskRepository).findById(taskId);
        verify(taskMapper).toDto(task);
    }

    @Test
    void findById_notFound() {
        //Arrange
        when(taskRepository.findById(taskId)).thenReturn(Optional.empty());

        //Act & Assert
        assertThrows(EntityNotFoundByIdException.class,
                () -> taskService.findById(taskId.toString()));
        verify(taskRepository).findById(taskId);
    }

    @Test
    void delete() {
        //Arrange
        when(taskRepository.findById(taskId)).thenReturn(Optional.of(task));

        //Act
        taskService.delete(taskId.toString());

        //Assert
        verify(taskRepository).findById(taskId);
        verify(taskRepository).delete(task);
    }

    @Test
    void delete_notFound() {
        //Arrange
        when(taskRepository.findById(taskId)).thenReturn(Optional.empty());

        //Act & Assert
        assertThrows(EntityNotFoundByIdException.class,
                () -> taskService.delete(taskId.toString()));
        verify(taskRepository).findById(taskId);
        verify(taskRepository, never()).delete(any());
    }
}