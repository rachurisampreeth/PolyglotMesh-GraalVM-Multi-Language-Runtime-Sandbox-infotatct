package com.polyglotmesh.api;

import com.polyglotmesh.data.MockDataStore;
import com.polyglotmesh.data.Product;
import com.polyglotmesh.data.Order;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/data")
public class DataController {

    private final MockDataStore dataStore;

    public DataController(MockDataStore dataStore) {
        this.dataStore = dataStore;
    }

    @GetMapping("/products")
    public Mono<List<Product>> getProducts(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String category) {

        List<Product> products = dataStore.getProducts().stream()
                .filter(product -> name == null || name.isBlank()
                        || product.name().toLowerCase()
                        .contains(name.trim().toLowerCase()))
                .filter(product -> category == null || category.isBlank()
                        || product.category().equalsIgnoreCase(category.trim()))
                .collect(Collectors.toList());

        return Mono.just(products);
    }

    @GetMapping("/orders")
    public Mono<List<Order>> getOrders(
            @RequestParam(required = false) String status) {

        List<Order> orders = dataStore.getOrders().stream()
                .filter(order -> status == null || status.isBlank()
                        || order.status().equalsIgnoreCase(status.trim()))
                .collect(Collectors.toList());

        return Mono.just(orders);
    }
}
