package com.polyglotmesh.api;

import com.polyglotmesh.data.MockDataStore;
import com.polyglotmesh.data.Product;
import com.polyglotmesh.data.Order;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("/api/data")
public class DataController {

    private final MockDataStore dataStore;

    public DataController(MockDataStore dataStore) {
        this.dataStore = dataStore;
    }

    @GetMapping("/products")
    public Mono<List<Product>> getProducts() {
        return Mono.just(dataStore.getProducts());
    }

    @GetMapping("/orders")
    public Mono<List<Order>> getOrders() {
        return Mono.just(dataStore.getOrders());
    }
}
