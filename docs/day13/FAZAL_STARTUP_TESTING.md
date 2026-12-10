# Day 13 - Fazal
## Startup Testing and Native Image Limitations

### Objective
Evaluate application startup behavior and record
limitations affecting JVM-versus-native comparison.

### Test Environment
- Windows
- Oracle GraalVM JDK
- Spring Boot
- Maven
- Linux / WSL native compilation environment

### Test Activities
- Verified JVM application startup.
- Investigated native compilation prerequisites.
- Recorded native compilation blockers.
- Identified startup comparison requirements.
- Documented why a native-versus-JVM performance
  comparison could not be completed.

### JVM Startup Observation
A packaged Spring Boot application started successfully
using java -jar.

An earlier observed startup completed in approximately
16 seconds. This was an individual observation rather
than a controlled benchmark.

### Native Startup Observation
Unavailable.

A complete native executable was not produced.

### Conclusion
JVM startup was verified.

Native startup testing remains incomplete because
native compilation did not successfully finish.

No native performance improvement is claimed.
