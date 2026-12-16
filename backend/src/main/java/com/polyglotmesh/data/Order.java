package com.polyglotmesh.data;

import java.math.BigDecimal;
import java.time.LocalDate;

public record Order(
        Long id,
        Long productId,
        int quantity,
        BigDecimal totalAmount,
        String status,
        LocalDate orderDate
) {}
