# Day 13 - Sampreeth
## GraalVM Native Image Investigation and Fallback

### Objective
Investigate Native Image compilation and identify a
practical fallback when compilation is blocked.

### Activities
- Reviewed Native Image compilation requirements.
- Attempted native compilation in Windows and Linux environments.
- Investigated Windows security restrictions affecting build tools.
- Investigated Linux build resource requirements.
- Examined compatibility concerns involving GraalVM guest runtimes.
- Retained the working JVM-based execution environment.

### Results
The application continued to run successfully on the GraalVM JVM.

A complete native executable was not produced.

### Fallback Strategy
Continue using the verified GraalVM JVM runtime.

Retain Native Image configuration for future investigation,
without representing native compilation as completed.

### Limitations
Native startup time and native executable performance
could not be validated without a successful native build.
