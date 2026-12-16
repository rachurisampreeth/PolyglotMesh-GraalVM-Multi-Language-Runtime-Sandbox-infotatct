package com.polyglotmesh.api;

import com.polyglotmesh.comparison.ComparisonHistory;
import com.polyglotmesh.comparison.ComparisonModels.*;
import com.polyglotmesh.comparison.ComparisonService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.reactive.server.WebTestClient;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@WebFluxTest(ComparisonController.class)
@Import(ApiErrors.class)
class ComparisonControllerTest {

    @Autowired
    private WebTestClient webTestClient;

    @MockBean
    private ComparisonService comparisonService;

    @MockBean
   private ComparisonHistory comparisonHistory;

    @Test
    void rejectsHistoryLimitBelowOne() {

        webTestClient.get()
                .uri("/api/metrics/history?limit=0")
                .exchange()
                .expectStatus().isBadRequest();
    }

    @Test
    void rejectsHistoryLimitAboveFifty() {

        webTestClient.get()
                .uri("/api/metrics/history?limit=51")
                .exchange()
                .expectStatus().isBadRequest();
    }

    @Test
    void returnsHistoryForValidLimit() {

        when(comparisonHistory.getLatest(10))
                .thenReturn(List.of());

        webTestClient.get()
                .uri("/api/metrics/history")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .json("[]");

        verify(comparisonHistory).getLatest(10);
    }

    @Test
    void rejectsInvalidIterations() {

        webTestClient.post()
                .uri("/api/compare-metrics")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue("""
                    {
                      "execution": {
                        "mode": "single",
                        "language": "javascript",
                        "code": "result = 1"
                      },
                      "iterations": 11
                    }
                    """)
                .exchange()
                .expectStatus().isBadRequest();

        verify(comparisonService, never()).compare(any());
    }
}

