package com.polyglotmesh.api;

import com.polyglotmesh.comparison.ComparisonModels.*;
import com.polyglotmesh.comparison.ComparisonService;
import com.polyglotmesh.comparison.ComparisonHistory;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class ComparisonController {

    private final ComparisonService comparisonService;
    private final ComparisonHistory comparisonHistory;

    public ComparisonController(
            ComparisonService comparisonService,
            ComparisonHistory comparisonHistory) {

        this.comparisonService = comparisonService;
        this.comparisonHistory = comparisonHistory;
    }

    @PostMapping("/compare-metrics")
    public Mono<CompareResponse> compare(
            @Valid @RequestBody CompareRequest request) {

        return Mono.fromCallable(() -> {
            CompareResponse response = comparisonService.compare(request);
            comparisonHistory.add(response);
            return response;
        }).subscribeOn(Schedulers.boundedElastic());
    }

    @GetMapping("/metrics/history")
    public Mono<?> history(
            @RequestParam(defaultValue = "10") int limit) {

        return Mono.fromCallable(() -> {
            if (limit < 1 || limit > 50) {
                throw new IllegalArgumentException(
                    "limit must be between 1 and 50"
                );
            }
            return comparisonHistory.getLatest(limit);
        }).subscribeOn(Schedulers.boundedElastic());
    }

    @PostMapping("/mock-rest/execute")
    public MockRestResponse mockExecute(
            @RequestBody MockRestRequest request) {

        return new MockRestResponse(
            "success",
            request.input() == null
                ? Map.of()
                : request.input(),
            "local-http-echo"
        );
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> badRequest(
            IllegalArgumentException ex) {

        return Map.of(
            "error",
            ex.getMessage() == null
                ? "Invalid request"
                : ex.getMessage()
        );
    }
}
