# Day 17 - Java Runtime Integration Plan

## Objective

Extend PolyglotMesh to support Java program execution
alongside the existing Python and JavaScript runtimes.

## Current Runtime Status

- Python execution is supported.
- JavaScript execution is supported.
- Java source editing is supported.
- Java syntax highlighting is supported.
- Java compilation and execution remain pending.

## Proposed Architecture

- Accept Java source code through the frontend editor.
- Forward execution requests to the Spring Boot backend.
- Validate the incoming source and request size.
- Create an isolated temporary execution environment.
- Compile Java source using the Java compiler.
- Execute compiled bytecode inside an isolated JVM.
- Capture standard output and standard error.
- Return structured execution results.
- Remove temporary execution files after completion.

## Proposed Security Requirements

- Disable external network access.
- Prevent access to host filesystem resources.
- Run execution containers as non-root users.
- Disable privileged container execution.
- Restrict Linux capabilities.
- Apply process and thread limits.
- Restrict available CPU resources.
- Enforce container memory limits.
- Limit temporary storage usage.
- Avoid mounting sensitive host directories.
- Never expose the Docker socket to submitted programs.

## Proposed Resource Limits

| Resource | Limit |
| --- | --- |
| Java version | 21 |
| Execution timeout | 30 seconds |
| JVM heap | 128 MB |
| Container memory | 512 MB |
| CPU allocation | 1 core |
| Maximum output | 64 KB |
| Network access | Disabled |

## Compilation Workflow

1. Receive Java source code.
2. Validate request parameters.
3. Generate a unique execution identifier.
4. Create an isolated working directory.
5. Store source code in the working directory.
6. Invoke the compiler inside the isolated environment.
7. Capture compilation diagnostics.
8. Execute only after successful compilation.
9. Return the execution result.
10. Destroy the temporary environment.

## Proposed Error Categories

- Invalid source code.
- Compilation failure.
- Runtime exception.
- Execution timeout.
- Memory limit exceeded.
- Output limit exceeded.
- Sandbox initialization failure.

## Planned Test Cases

- Basic Hello World program.
- Arithmetic operations.
- Array manipulation.
- String processing.
- Collection operations.
- Recursive algorithms.
- Invalid Java syntax.
- Division by zero.
- Infinite loop termination.
- Excessive memory allocation.
- Unauthorized filesystem access.
- Unauthorized network access.
- Excessive console output.
- Concurrent execution requests.

## Frontend Integration

- Enable execution controls for Java.
- Display compilation errors in the console.
- Display runtime errors separately.
- Show execution duration.
- Preserve existing Python and JavaScript functionality.
- Prevent duplicate execution requests.

## Acceptance Criteria

- Valid Java programs compile and execute.
- Invalid programs return meaningful diagnostics.
- Resource limits are enforced.
- Execution environments are cleaned up.
- Existing language runtimes remain functional.
- Submitted programs cannot access host resources.

## Implementation Status

This document describes the proposed Java execution
architecture and validation requirements.

Implementation and security verification remain pending.
