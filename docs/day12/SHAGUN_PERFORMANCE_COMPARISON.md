# Day 12 - Shagun
## GraalVM vs Mock REST Comparison

### Objective
Compare equivalent pricing operations using GraalVM
and a mock REST implementation.

### Test Input
{
  "productId": "p2",
  "quantity": 2,
  "discountPercent": 10
}

### Expected Output
Final price: INR 2700

### Comparison Parameters
- Execution duration
- Minimum response time
- Maximum response time
- Average execution time
- Output correctness
- Number of iterations

### Observed Comparison
Iterations: 10

GraalVM average: 136.87532 ms
Mock REST average: 56.45741 ms

GraalVM minimum: 108.359 ms
GraalVM maximum: 211.4765 ms

Mock REST minimum: 48.311 ms
Mock REST maximum: 63.9834 ms

Both approaches returned the same pricing result.

### Important Limitation
These measurements are illustrative.

The two implementations have different execution
characteristics, and the mock REST endpoint includes
configured delay.

These figures do not establish that one architecture
is generally faster than the other.
