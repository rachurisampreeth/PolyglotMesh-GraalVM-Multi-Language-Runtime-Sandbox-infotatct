package com.polyglotmesh.api;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.test.web.reactive.server.WebTestClient;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

@WebFluxTest(MockPriceController.class)
class MockPriceControllerTest {

    @Autowired
    private WebTestClient webTestClient;

    @Test
    void shouldReturnMockPriceAfterArtificialDelay() {

        long start = System.nanoTime();

        webTestClient.post()
                .uri("/mock/price")
                .bodyValue(new MockPriceController.MockPriceRequest("Laptop"))
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.status").isEqualTo("success")
                .jsonPath("$.productName").isEqualTo("Laptop")
                .jsonPath("$.price").isEqualTo(499.00)
                .jsonPath("$.currency").isEqualTo("INR")
                .jsonPath("$.source").isEqualTo("mock-price-service");

        long elapsedMs = Duration.ofNanos(
                System.nanoTime() - start
        ).toMillis();

        assertTrue(elapsedMs >= 1800,
                "Response should include approximately 2 seconds delay");
    }

    @Test
    void shouldRejectBlankProductName() {

        webTestClient.post()
                .uri("/mock/price")
                .bodyValue(new MockPriceController.MockPriceRequest("   "))
                .exchange()
                .expectStatus().isBadRequest();
    }

    @Test
    void shouldRejectMissingProductName() {

        webTestClient.post()
                .uri("/mock/price")
                .contentType(org.springframework.http.MediaType.APPLICATION_JSON)
                .bodyValue("{}")
                .exchange()
                .expectStatus().isBadRequest();
    }

    @Test
    void shouldReturnDefaultPrice() {

        webTestClient.get()
                .uri("/mock/price")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.status").isEqualTo("success")
                .jsonPath("$.price").isEqualTo(100)
                .jsonPath("$.source").isEqualTo("mock-rest");
    }

    @Test
    void shouldReturnCustomPrice() {

        webTestClient.get()
                .uri("/mock/price?price=250")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.status").isEqualTo("success")
                .jsonPath("$.price").isEqualTo(250)
                .jsonPath("$.source").isEqualTo("mock-rest");
    }
}
