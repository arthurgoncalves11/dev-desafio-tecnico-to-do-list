package com.desafio.tecnico.arthur.dev.ottimizza.mapper;

import com.desafio.tecnico.arthur.dev.ottimizza.dto.TagRequestDto;
import com.desafio.tecnico.arthur.dev.ottimizza.dto.TagResponseDto;
import com.desafio.tecnico.arthur.dev.ottimizza.entity.Tag;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class TagMapperTest {

    private TagMapper tagMapper;

    @BeforeEach
    void setUp() {
        tagMapper = new TagMapper();
    }

    @Test
    @DisplayName("Should convert Tag entity to TagResponseDto successfully")
    void toDto_ShouldConvertEntityToDto() {
        // Arrange
        UUID tagId = UUID.randomUUID();
        Tag tag = Tag.builder()
                .id(tagId)
                .name("bug")
                .build();

        // Act
        TagResponseDto result = tagMapper.toDto(tag);

        // Assert
        assertNotNull(result);
        assertEquals(tagId, result.id());
        assertEquals("bug", result.name());
    }

    @Test
    @DisplayName("Should convert TagRequestDto to Tag entity successfully")
    void toEntity_ShouldConvertDtoToEntity() {
        // Arrange
        TagRequestDto requestDto = new TagRequestDto("feature");

        // Act
        Tag result = tagMapper.toEntity(requestDto);

        // Assert
        assertNotNull(result);
        assertNull(result.getId());
        assertEquals("feature", result.getName());
    }

    @Test
    @DisplayName("Should throw NullPointerException when toDto receives null")
    void toDto_ShouldThrowOnNull() {
        assertThrows(NullPointerException.class, () -> tagMapper.toDto(null));
    }

}