package com.desafio.tecnico.arthur.dev.ottimizza.repository;

import com.desafio.tecnico.arthur.dev.ottimizza.entity.Board;
import com.desafio.tecnico.arthur.dev.ottimizza.entity.ColumnEntity;
import com.desafio.tecnico.arthur.dev.ottimizza.entity.Task;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;
import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

@DataJpaTest
@ActiveProfiles("test")
class TaskRepositoryTest {
    @Autowired
    private EntityManager entityManager;

    @Autowired
    private TaskRepository taskRepository;

    @Test
    @DisplayName("Should return all tasks for a given column ID")
    void findAllByColumnIdSuccess() {
        // Given
        String nameTask = "Iniciar projeto";
        Task task = createTask(nameTask);

        // When
        List<Task> tasksFound = taskRepository.findAllByColumnId(task.getColumn().getId());

        // Then
        assertThat(tasksFound).hasSize(1);
        assertThat(tasksFound.get(0).getName()).isEqualTo(nameTask);
        assertThat(tasksFound.get(0).getColumn().getId()).isEqualTo(task.getColumn().getId());
    }

    @Test
    @DisplayName("Should return empty list when no tasks are found for a given column ID")
    void findAllByColumnIdShouldReturnEmptyListWhenColumnHasNoTasks() {
        // Given
        ColumnEntity column = createColumn();

        // When
        List<Task> tasksFound = taskRepository.findAllByColumnId(column.getId());

        // Then
        assertThat(tasksFound).isEmpty();
    }

    @Test
    @DisplayName("Sould return multiple tasks for a given column ID")
    void findAllByColumnIdShouldReturnMultipleTasks() {
        // Given
        Task task1 = createTask("Tarefa 1");
        ColumnEntity column = task1.getColumn();
        createTaskForColumn("Tarefa 2", column);
        createTaskForColumn("Tarefa 3", column);

        // When
        List<Task> tasksFound = taskRepository.findAllByColumnId(column.getId());

        // Then
        assertThat(tasksFound).hasSize(3);
        assertThat(tasksFound).extracting(Task::getName)
                .containsExactlyInAnyOrder("Tarefa 1", "Tarefa 2", "Tarefa 3");
    }

    private Task createTask(String name) {
        ColumnEntity columnEntity = createColumn();
        return createTaskForColumn(name, columnEntity);
    }

    private Task createTaskForColumn(String name, ColumnEntity column) {
        Task task = Task.builder()
                .name(name)
                .column(column)
                .completed(false)
                .position(0)
                .build();
        entityManager.persist(task);
        return task;
    }

    private ColumnEntity createColumn() {
        Board board = createBoard();
        ColumnEntity columnEntity = ColumnEntity.builder()
                .name("Column 1")
                .position(0)
                .board(board)
                .build();
        entityManager.persist(columnEntity);
        return columnEntity;
    }

    private Board createBoard() {
        Board board = Board.builder()
                .name("Test Board")
                .build();
        entityManager.persist(board);
        return board;
    }

}