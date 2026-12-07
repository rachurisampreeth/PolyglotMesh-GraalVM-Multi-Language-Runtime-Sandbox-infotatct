package com.polyglotmesh.api;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.time.Duration;

@RestController
@RequestMapping("/mock")
public class MockPriceController {

    private static final Duration ARTIFICIAL_DELAY =
            Duration.ofSeconds(2);

    @PostMapping("/price")
    public Mono<MockPriceResponse> getPrice(
            @Valid @RequestBody MockPriceRequest request) {

        return Mono.delay(ARTIFICIAL_DELAY)
                .map(ignored -> new MockPriceResponse(
                        "success",
                        request.productName(),
                        499.00,
                        "INR",
                        "mock-price-service"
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
