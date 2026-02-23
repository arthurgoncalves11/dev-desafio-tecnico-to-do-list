package com.desafio.tecnico.arthur.dev.ottimizza.service;

import com.desafio.tecnico.arthur.dev.ottimizza.dto.TagRequestDto;
import com.desafio.tecnico.arthur.dev.ottimizza.dto.TagResponseDto;
import com.desafio.tecnico.arthur.dev.ottimizza.entity.Tag;
import com.desafio.tecnico.arthur.dev.ottimizza.exception.EntityNotFoundByIdException;
import com.desafio.tecnico.arthur.dev.ottimizza.mapper.TagMapper;
import com.desafio.tecnico.arthur.dev.ottimizza.repository.TagRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class TagServiceTest {
    @Mock
    private TagRepository tagRepository;

    @Mock
    private TagMapper tagMapper;

    @InjectMocks
    private TagService tagService;

    private UUID tagId;
    private Tag tag;
    private TagRequestDto tagRequestDto;
    private TagResponseDto tagResponseDto;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        tagId = UUID.randomUUID();

        tag = new Tag();
        tag.setId(tagId);
        tag.setName("Bug");

        tagRequestDto = new TagRequestDto("Bug");
        tagResponseDto = new TagResponseDto(tagId, "Bug");
    }

    @Test
    void findAllShouldReturnAllTags() {
        // Arrange
        Tag tag2 = new Tag();
        tag2.setId(UUID.randomUUID());
        tag2.setName("Feature");
        TagResponseDto tagResponseDto2 = new TagResponseDto(tag2.getId(), "Feature");

        when(tagRepository.findAll()).thenReturn(List.of(tag, tag2));
        when(tagMapper.toDto(tag)).thenReturn(tagResponseDto);
        when(tagMapper.toDto(tag2)).thenReturn(tagResponseDto2);

        // Act
        List<TagResponseDto> result = tagService.findAll();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("Bug", result.get(0).name());
        assertEquals("Feature", result.get(1).name());
        verify(tagRepository).findAll();
        verify(tagMapper, times(2)).toDto(any(Tag.class));
    }

    @Test
    void createShouldCreateTag() {
        // Arrange
        when(tagMapper.toEntity(tagRequestDto)).thenReturn(tag);
        when(tagRepository.save(any(Tag.class))).thenReturn(tag);
        when(tagMapper.toDto(tag)).thenReturn(tagResponseDto);

        // Act
        TagResponseDto result = tagService.create(tagRequestDto);

        // Assert
        assertNotNull(result);
        assertEquals(tagId, result.id());
        assertEquals("Bug", result.name());
        verify(tagMapper).toEntity(tagRequestDto);
        verify(tagRepository).save(any(Tag.class));
        verify(tagMapper).toDto(tag);
    }

    @Test
    void findByIdShouldReturnTag() {
        // Arrange
        when(tagRepository.findById(tagId)).thenReturn(Optional.of(tag));
        when(tagMapper.toDto(tag)).thenReturn(tagResponseDto);

        // Act
        TagResponseDto result = tagService.findById(tagId.toString());

        // Assert
        assertNotNull(result);
        assertEquals(tagId, result.id());
        assertEquals("Bug", result.name());
        verify(tagRepository).findById(tagId);
        verify(tagMapper).toDto(tag);
    }

    @Test
    void findByIdShouldThrowExceptionWhenNotFound() {
        // Arrange
        UUID invalidId = UUID.randomUUID();
        when(tagRepository.findById(invalidId)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(EntityNotFoundByIdException.class,
                () -> tagService.findById(invalidId.toString()));
        verify(tagRepository).findById(invalidId);
        verify(tagMapper, never()).toDto(any());
    }

    @Test
    void updateShouldUpdateTag() {
        // Arrange
        TagRequestDto updateRequest = new TagRequestDto("Critical Bug");
        Tag updatedTag = new Tag();
        updatedTag.setId(tagId);
        updatedTag.setName("Critical Bug");
        TagResponseDto updatedResponse = new TagResponseDto(tagId, "Critical Bug");

        when(tagRepository.findById(tagId)).thenReturn(Optional.of(tag));
        when(tagRepository.save(any(Tag.class))).thenReturn(updatedTag);
        when(tagMapper.toDto(updatedTag)).thenReturn(updatedResponse);

        // Act
        TagResponseDto result = tagService.update(tagId.toString(), updateRequest);

        // Assert
        assertNotNull(result);
        assertEquals(tagId, result.id());
        assertEquals("Critical Bug", result.name());
        verify(tagRepository).findById(tagId);
        verify(tagRepository).save(any(Tag.class));
        verify(tagMapper).toDto(updatedTag);
    }

    @Test
    void updateShouldThrowExceptionWhenNotFound() {
        // Arrange
        UUID invalidId = UUID.randomUUID();
        when(tagRepository.findById(invalidId)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(EntityNotFoundByIdException.class,
                () -> tagService.update(invalidId.toString(), tagRequestDto));
        verify(tagRepository).findById(invalidId);
        verify(tagRepository, never()).save(any());
    }

    @Test
    void deleteShouldDeleteTag() {
        // Arrange
        when(tagRepository.findById(tagId)).thenReturn(Optional.of(tag));
        doNothing().when(tagRepository).delete(tag);

        // Act
        tagService.delete(tagId.toString());

        // Assert
        verify(tagRepository).findById(tagId);
        verify(tagRepository).delete(tag);
    }

    @Test
    void deleteShouldThrowExceptionWhenNotFound() {
        // Arrange
        UUID invalidId = UUID.randomUUID();
        when(tagRepository.findById(invalidId)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(EntityNotFoundByIdException.class,
                () -> tagService.delete(invalidId.toString()));
        verify(tagRepository).findById(invalidId);
        verify(tagRepository, never()).delete(any());
    }
}