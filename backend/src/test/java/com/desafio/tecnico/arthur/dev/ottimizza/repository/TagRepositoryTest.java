package com.desafio.tecnico.arthur.dev.ottimizza.repository;

import com.desafio.tecnico.arthur.dev.ottimizza.entity.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataJpaTest
class TagRepositoryTest {

    @Autowired
    private TagRepository tagRepository;

    @Test
    void shouldFindByNameIn() {
        Tag tag1 = new Tag();
        tag1.setName("Java");
        Tag tag2 = new Tag();
        tag2.setName("Spring");
        Tag tag3 = new Tag();
        tag3.setName("Maven");

        Tag tag1Saved = tagRepository.save(tag1);
        Tag tag2Saved = tagRepository.save(tag2);
        Tag tag3Saved = tagRepository.save(tag3);

        Set<String> names = Set.of("Java", "Spring");
        Set<Tag> foundTags = tagRepository.findByNameIn(names);

        assertEquals(names.size(), foundTags.size());
        assertTrue(foundTags.stream().anyMatch(t -> t.getId().equals(tag1Saved.getId())));
        assertTrue(foundTags.stream().anyMatch(t -> t.getId().equals(tag2Saved.getId())));
    }

    @Test
    void shouldReturnEmptySetWhenNoTagsMatchNames() {
        Tag tag1 = new Tag();
        tag1.setName("Java");
        tagRepository.save(tag1);
        Set<String> names = Set.of("NonExistent");
        Set<Tag> foundTags = tagRepository.findByNameIn(names);

        assertTrue(foundTags.isEmpty());
    }
}