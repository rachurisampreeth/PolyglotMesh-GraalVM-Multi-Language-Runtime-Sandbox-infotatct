package com.polyglotmesh.api;

import com.polyglotmesh.persistence.Snippet;
import com.polyglotmesh.persistence.SnippetRepository;
import com.polyglotmesh.service.PolyglotExecutionService;
import com.polyglotmesh.service.TemplateCatalog;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.reactive.server.WebTestClient;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@WebFluxTest(WorkspaceController.class)
@Import(ApiErrors.class)
class SnippetControllerTest {

    @Autowired
    private WebTestClient webTestClient;

    @MockBean
    private SnippetRepository snippets;

    @MockBean
    private PolyglotExecutionService executionService;

    @MockBean
    private TemplateCatalog templates;

    @MockBean
    private com.polyglotmesh.persistence.ExecutionLogRepository logs;

    private String requestBody(String title) {
        return """
            {
              "title": "%s",
              "mode": "single",
              "language": "javascript",
              "code": "result = 10 + 20"
            }
            """.formatted(title);
    }

    private Snippet sampleSnippet(String id, String title) {
        Snippet snippet = new Snippet();
        snippet.setId(id);
        snippet.setTitle(title);
        snippet.setMode("single");
        snippet.setLanguage("javascript");
        snippet.setCode("result = 10 + 20");
        snippet.setUpdatedAt(Instant.now());
        return snippet;
    }

    @Test
    void shouldGetAllSnippets() {
        when(snippets.findAllByOrderByUpdatedAtDesc()).thenReturn(List.of());

        webTestClient.get()
            .uri("/api/snippets")
            .exchange()
            .expectStatus().isOk()
            .expectBody()
            .json("[]");

        verify(snippets).findAllByOrderByUpdatedAtDesc();
    }

    @Test
    void shouldCreateSnippet() {
        when(snippets.save(any(Snippet.class)))
            .thenAnswer(invocation -> invocation.getArgument(0));

        webTestClient.post()
            .uri("/api/snippets")
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(requestBody("JavaScript Basics"))
            .exchange()
            .expectStatus().isCreated()
            .expectBody()
            .jsonPath("$.title").isEqualTo("JavaScript Basics")
            .jsonPath("$.mode").isEqualTo("single");

        verify(snippets).save(any(Snippet.class));
    }

    @Test
    void shouldUpdateSnippet() {
        when(snippets.findById("test-id"))
            .thenReturn(Optional.of(sampleSnippet("test-id", "Old Title")));
        when(snippets.save(any(Snippet.class)))
            .thenAnswer(invocation -> invocation.getArgument(0));

        webTestClient.put()
            .uri("/api/snippets/test-id")
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(requestBody("Updated Title"))
            .exchange()
            .expectStatus().isOk()
            .expectBody()
            .jsonPath("$.title").isEqualTo("Updated Title");

        verify(snippets).save(any(Snippet.class));
    }

    @Test
    void shouldDeleteSnippet() {
        when(snippets.existsById("test-id")).thenReturn(true);
        doNothing().when(snippets).deleteById("test-id");

        webTestClient.delete()
            .uri("/api/snippets/test-id")
            .exchange()
            .expectStatus().isNoContent();

        verify(snippets).deleteById("test-id");
    }

    @Test
    void shouldRejectInvalidSnippetMode() {
        String body = """
            {
              "title": "Invalid Script",
              "mode": "unknown",
              "language": "javascript",
              "code": "result = 1"
            }
            """;

        webTestClient.post()
            .uri("/api/snippets")
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(body)
            .exchange()
            .expectStatus().isBadRequest();

        verify(snippets, never()).save(any(Snippet.class));
    }

    @Test
    void shouldReturnNotFoundForMissingSnippet() {
        when(snippets.findById(anyString())).thenReturn(Optional.empty());

        webTestClient.put()
            .uri("/api/snippets/missing-id")
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(requestBody("Updated"))
            .exchange()
            .expectStatus().isNotFound();
    }
}
