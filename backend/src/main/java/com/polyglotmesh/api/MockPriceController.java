package com.polyglotmesh.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.Map;

@RestController
@RequestMapping("/mock")
public class MockPriceController {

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
}
