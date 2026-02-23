package com.desafio.tecnico.arthur.dev.ottimizza.config;

import com.desafio.tecnico.arthur.dev.ottimizza.entity.Board;
import com.desafio.tecnico.arthur.dev.ottimizza.entity.ColumnEntity;
import com.desafio.tecnico.arthur.dev.ottimizza.entity.Tag;
import com.desafio.tecnico.arthur.dev.ottimizza.entity.Task;
import com.desafio.tecnico.arthur.dev.ottimizza.repository.BoardRepository;
import com.desafio.tecnico.arthur.dev.ottimizza.repository.ColumnRepository;
import com.desafio.tecnico.arthur.dev.ottimizza.repository.TagRepository;
import com.desafio.tecnico.arthur.dev.ottimizza.repository.TaskRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.List;

@Configuration
public class InitialLoadingData {

    private final BoardRepository boardRepository;
    private final TaskRepository taskRepository;
    private final ColumnRepository columnRepository;
    private final TagRepository tagRepository;

    public InitialLoadingData(BoardRepository boardRepository, TaskRepository taskRepository, ColumnRepository columnRepository, TagRepository tagRepository) {
        this.boardRepository = boardRepository;
        this.taskRepository = taskRepository;
        this.columnRepository = columnRepository;
        this.tagRepository = tagRepository;
    }

    @Bean
    CommandLineRunner init() {
        return args -> {
            if (boardRepository.count() == 0) {
                // Criar tags
                Tag urgent = Tag.builder().name("Urgent").build();
                Tag bug = Tag.builder().name("Bug").build();
                Tag feature = Tag.builder().name("Feature").build();
                Tag improvement = Tag.builder().name("Improvement").build();
                Tag documentation = Tag.builder().name("Documentation").build();

                List<Tag> tags = tagRepository.saveAll(Arrays.asList(urgent, bug, feature, improvement, documentation));

                // Criar board
                Board board = Board.builder().name("Development Board").build();
                board = boardRepository.save(board);

                // Criar colunas
                ColumnEntity todoColumn = ColumnEntity.builder()
                        .name("To Do")
                        .position(1)
                        .board(board)
                        .build();

                ColumnEntity inProgressColumn = ColumnEntity.builder()
                        .name("In Progress")
                        .position(2)
                        .board(board)
                        .build();

                ColumnEntity doneColumn = ColumnEntity.builder()
                        .name("Done")
                        .position(3)
                        .board(board)
                        .build();

                List<ColumnEntity> columns = columnRepository.saveAll(Arrays.asList(todoColumn, inProgressColumn, doneColumn));

                // Criar tasks
                Task task1 = Task.builder()
                        .name("Fix login bug")
                        .position(1)
                        .createdAt(Instant.now())
                        .dueDate(Instant.now().plus(3, ChronoUnit.DAYS))
                        .completed(false)
                        .column(columns.get(0))
                        .tags(new java.util.HashSet<>(Arrays.asList(tags.get(1))))
                        .build();

                Task task2 = Task.builder()
                        .name("Implement user profile")
                        .position(1)
                        .createdAt(Instant.now())
                        .dueDate(Instant.now().plus(7, ChronoUnit.DAYS))
                        .completed(false)
                        .column(columns.get(1))
                        .tags(new java.util.HashSet<>(Arrays.asList(tags.get(2))))
                        .build();

                Task task3 = Task.builder()
                        .name("Update API documentation")
                        .position(2)
                        .createdAt(Instant.now().minus(1, ChronoUnit.DAYS))
                        .dueDate(Instant.now().plus(2, ChronoUnit.DAYS))
                        .completed(false)
                        .column(columns.get(1))
                        .tags(new java.util.HashSet<>(Arrays.asList(tags.get(4))))
                        .build();

                Task task4 = Task.builder()
                        .name("Optimize database queries")
                        .position(1)
                        .createdAt(Instant.now().minus(5, ChronoUnit.DAYS))
                        .dueDate(Instant.now().plus(1, ChronoUnit.DAYS))
                        .completed(true)
                        .column(columns.get(2))
                        .tags(new java.util.HashSet<>(Arrays.asList(tags.get(3))))
                        .build();

                Task task5 = Task.builder()
                        .name("Security vulnerability patch")
                        .position(2)
                        .createdAt(Instant.now())
                        .dueDate(Instant.now().plus(1, ChronoUnit.DAYS))
                        .completed(false)
                        .column(columns.get(0))
                        .tags(new java.util.HashSet<>(Arrays.asList(tags.get(0), tags.get(1))))
                        .build();

                taskRepository.saveAll(Arrays.asList(task1, task2, task3, task4, task5));
            }
        };
    }
}
