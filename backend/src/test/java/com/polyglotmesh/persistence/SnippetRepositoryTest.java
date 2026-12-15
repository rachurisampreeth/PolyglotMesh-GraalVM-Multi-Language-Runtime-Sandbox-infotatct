package com.polyglotmesh.persistence;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class SnippetRepositoryTest {

    @Autowired
    private SnippetRepository repository;

    @Test
    void shouldCreateAndReadSnippet() {
        Snippet snippet = createSnippet("Java Basics", Instant.now());

        Snippet saved = repository.save(snippet);

        Optional<Snippet> found = repository.findById(saved.getId());

        assertTrue(found.isPresent());
        assertEquals("Java Basics", found.get().getTitle());
        assertEquals("single", found.get().getMode());
        assertEquals("javascript", found.get().getLanguage());
    }

    @Test
    void shouldUpdateSnippet() {
        Snippet snippet = repository.save(
            createSnippet("Old Title", Instant.now())
        );

        snippet.setTitle("Updated Title");
        repository.save(snippet);

        Snippet updated = repository.findById(snippet.getId()).orElseThrow();

        assertEquals("Updated Title", updated.getTitle());
    }

    @Test
    void shouldDeleteSnippet() {
        Snippet snippet = repository.save(
            createSnippet("Delete Me", Instant.now())
        );

        String id = snippet.getId();

        assertTrue(repository.existsById(id));

        repository.deleteById(id);

        assertFalse(repository.existsById(id));
    }

    @Test
    void shouldReturnSnippetsInUpdatedOrder() {
        Snippet older = repository.save(
            createSnippet("Older", Instant.parse("2026-12-14T10:00:00Z"))
        );

        Snippet newer = repository.save(
            createSnippet("Newer", Instant.parse("2026-12-15T10:00:00Z"))
        );

        List<Snippet> snippets = repository.findAllByOrderByUpdatedAtDesc();

        assertEquals(newer.getId(), snippets.get(0).getId());
        assertEquals(older.getId(), snippets.get(1).getId());
    }

    private Snippet createSnippet(String title, Instant updatedAt) {
        Snippet snippet = new Snippet();
        snippet.setId(java.util.UUID.randomUUID().toString());
        snippet.setTitle(title);
        snippet.setMode("single");
        snippet.setLanguage("javascript");
        snippet.setCode("result = 10 + 20");
        snippet.setUpdatedAt(updatedAt);
        return snippet;
    }
}
