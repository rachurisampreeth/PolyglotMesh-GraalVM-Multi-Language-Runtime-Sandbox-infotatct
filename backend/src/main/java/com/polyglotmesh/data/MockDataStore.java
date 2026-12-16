package com.polyglotmesh.data;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Component
public class MockDataStore {

    private final List<Product> products = List.of(
            new Product(1L, "Laptop", "Electronics", new BigDecimal("55000.00"), 10),
            new Product(2L, "Smartphone", "Electronics", new BigDecimal("25000.00"), 20),
            new Product(3L, "Headphones", "Accessories", new BigDecimal("1500.00"), 35),
            new Product(4L, "Keyboard", "Accessories", new BigDecimal("1200.00"), 15),
            new Product(5L, "Office Chair", "Furniture", new BigDecimal("7500.00"), 8)
    );

    private final List<Order> orders = List.of(
            new Order(101L, 1L, 1, new BigDecimal("55000.00"), "DELIVERED", LocalDate.of(2026, 12, 10)),
            new Order(102L, 2L, 2, new BigDecimal("50000.00"), "PROCESSING", LocalDate.of(2026, 12, 11)),
            new Order(103L, 3L, 3, new BigDecimal("4500.00"), "SHIPPED", LocalDate.of(2026, 12, 12)),
            new Order(104L, 4L, 1, new BigDecimal("1200.00"), "PENDING", LocalDate.of(2026, 12, 13))
    );

    public List<Product> getProducts() {
        return products;
    }

    public List<Order> getOrders() {
        return orders;
    }
}
