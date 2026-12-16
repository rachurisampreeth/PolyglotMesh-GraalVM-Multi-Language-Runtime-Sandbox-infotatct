package com.polyglotmesh.comparison;

import com.polyglotmesh.comparison.ComparisonModels.CompareResponse;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.ArrayDeque;
import java.util.List;

@Component
public class ComparisonHistory {

    private static final int MAX_RESULTS = 50;

    private final ArrayDeque<HistoryEntry> history = new ArrayDeque<>();

    public synchronized void add(CompareResponse response) {
        history.addFirst(new HistoryEntry(Instant.now(), response));

        while (history.size() > MAX_RESULTS) {
            history.removeLast();
        }
    }

    public synchronized List<HistoryEntry> getLatest(int limit) {
        return history.stream().limit(limit).toList();
    }

    public synchronized int size() {
        return history.size();
    }

    public record HistoryEntry(
            Instant timestamp,
            CompareResponse result
    ) {}
}
