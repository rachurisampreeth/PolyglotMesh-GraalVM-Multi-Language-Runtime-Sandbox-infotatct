package com.polyglotmesh.api;

import com.polyglotmesh.data.MockDataStore;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.reactive.server.WebTestClient;

import static org.mockito.Mockito.when;

@WebFluxTest(DataController.class)
@Import(ApiErrors.class)
class DataControllerTest {

    @Autowired
    private WebTestClient webTestClient;

    @MockBean
    private MockDataStore dataStore;

    @Test
    void returnsAllProducts() {
        when(dataStore.getProducts())
                .thenReturn(new MockDataStore().getProducts());

        webTestClient.get()
                .uri("/api/data/products")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.length()").isEqualTo(5)
                .jsonPath("$[0].name").isEqualTo("Laptop")
                .jsonPath("$[0].category").isEqualTo("Electronics")
                .jsonPath("$[0].price").isEqualTo(55000.00)
                .jsonPath("$[0].stock").isEqualTo(10)
                .jsonPath("$[4].name").isEqualTo("Office Chair");
    }

    @Test
    void returnsAllOrders() {
        when(dataStore.getOrders())
                .thenReturn(new MockDataStore().getOrders());

        webTestClient.get()
                .uri("/api/data/orders")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.length()").isEqualTo(4)
                .jsonPath("$[0].id").isEqualTo(101)
                .jsonPath("$[0].status").isEqualTo("DELIVERED")
                .jsonPath("$[0].quantity").isEqualTo(1)
                .jsonPath("$[3].id").isEqualTo(104)
                .jsonPath("$[3].status").isEqualTo("PENDING");
    }
}
