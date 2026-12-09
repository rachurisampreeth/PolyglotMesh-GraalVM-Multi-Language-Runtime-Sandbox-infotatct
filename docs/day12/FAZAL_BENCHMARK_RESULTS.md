# Day 12 - Fazal
## Ten-Iteration Benchmark Testing

### Objective
Record repeated execution measurements for the
GraalVM pricing workflow and mock REST comparison.

### Test Configuration
Product: p2
Quantity: 2
Discount: 10%
Expected price: INR 2700
Iterations: 10

### GraalVM Results (milliseconds)

| Iteration | Duration |
|-----------|----------|
| 1 | 140.3086 |
| 2 | 152.0195 |
| 3 | 129.5121 |
| 4 | 129.5562 |
| 5 | 131.0319 |
| 6 | 108.3590 |
| 7 | 130.9621 |
| 8 | 211.4765 |
| 9 | 120.6206 |
| 10 | 114.9067 |

### Summary
GraalVM average: 136.87532 ms
GraalVM minimum: 108.359 ms
GraalVM maximum: 211.4765 ms

Mock REST average: 56.45741 ms
Mock REST minimum: 48.311 ms
Mock REST maximum: 63.9834 ms

### Validation
Both approaches returned INR 2700.

### Observations
- Execution times vary between iterations.
- Repeated measurements provide more useful data
  than a single execution.
- Runtime warmup and environmental conditions can
  affect results.
- These measurements are not a controlled,
  production-grade performance benchmark.
