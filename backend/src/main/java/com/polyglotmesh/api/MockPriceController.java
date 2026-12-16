package com.polyglotmesh.api;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.Map;

@RestController
@RequestMapping("/mock")
public class MockPriceController {

    @PostMapping("/price")
    public Mono<MockPriceResponse> getProductPrice(
            @Valid @RequestBody MockPriceRequest request) {

        return Mono.delay(Duration.ofSeconds(2))
                .map(ignored -> new MockPriceResponse(
                        "success",
                        request.productName(),
                        499.00,
                        "INR",
                        "mock-price-service"
                ));
    }

    @GetMapping("/price")
    public Mono<Map<String, Object>> getPrice(
            @RequestParam(defaultValue = "100") BigDecimal price) {

        return Mono.delay(Duration.ofSeconds(1))
                .thenReturn(Map.of(
                        "status", "success",
                        "price", price,
                        "source", "mock-rest"
                ));
    }

    public record MockPriceRequest(
            @NotBlank String productName
    ) {}

    public record MockPriceResponse(
            String status,
            String productName,
            double price,
            String currency,
            String source
    ) {}
}
